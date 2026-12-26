package cmp453.group26.classroom.dsl.tests

import cmp453.group26.classroom.CampusTwin
import cmp453.group26.classroom.HVAC
import cmp453.group26.classroom.Light
import cmp453.group26.classroom.NotifyAction
import cmp453.group26.classroom.PowerAction
import cmp453.group26.classroom.SetHvacModeAction
import cmp453.group26.classroom.dsl.generator.ClassroomDslGenerator
import com.google.inject.Inject
import java.io.ByteArrayInputStream
import java.nio.charset.StandardCharsets
import java.util.List
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.xmi.impl.XMIResourceImpl
import org.eclipse.xtext.generator.GeneratorContext
import org.eclipse.xtext.generator.InMemoryFileSystemAccess
import org.eclipse.xtext.testing.InjectWith
import org.eclipse.xtext.testing.extensions.InjectionExtension
import org.eclipse.xtext.testing.util.ParseHelper
import org.eclipse.xtext.testing.validation.ValidationTestHelper
import org.eclipse.xtext.validation.Issue
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.^extension.ExtendWith

@ExtendWith(InjectionExtension)
@InjectWith(ClassroomDslInjectorProvider)
class ClassroomDslParsingTest {

	@Inject
	ParseHelper<CampusTwin> parseHelper

	@Inject extension ValidationTestHelper

	@Inject
	ClassroomDslGenerator generator

	@Test
	def void parseAndValidateEng101ValidModel() {
		val result = parseHelper.parse('''
			campus "Engineering Building" {
				classroom ENG-101 "Engineering Building Classroom" capacity 120 floor 1 {
					projector P1
					light L1
					hvac AC1 mode OFF
					sensor OS1 type OCCUPANCY interval 5 min
					sensor TS1 type TEMPERATURE interval 5 min
					sensor IS1 type ILLUMINANCE interval 5 min
				}

				course CENG301 "Software Engineering" enrolled 95 {
					slot MONDAY from 540 to 660 in ENG-101
				}

				rule "R-01 Automatic Lighting Control" for ENG-101 {
					when OCCUPANCY == 0 for 10 min
					then power TURN_OFF L1
				}

				rule "R-02 Temperature Control" for ENG-101 {
					when OCCUPANCY > 0 and TEMPERATURE > 26.0
					then set AC1 mode COOLING
				}

				rule "R-03 Classroom Capacity Warning" for ENG-101 {
					when OCCUPANCY_PERCENT > 90.0
					then notify "Classroom occupancy is approaching its capacity limit."
				}

				simulation "ENG-101 Simulation" classroom ENG-101 start 540 duration 120 step 5
			}
		''')

		Assertions.assertNotNull(result)
		val errors = result.eResource.errors
		Assertions.assertTrue(errors.isEmpty, '''Unexpected syntax/linking errors: «errors.join(", ")»''')

		// Verify model structure and resolved cross-references
		Assertions.assertEquals("Engineering Building", result.name)
		Assertions.assertEquals(1, result.classrooms.size)
		val eng101 = result.classrooms.head
		Assertions.assertEquals("ENG-101", eng101.id)
		Assertions.assertEquals(120, eng101.capacity)
		Assertions.assertEquals(3, eng101.equipment.size)
		Assertions.assertEquals(3, eng101.sensors.size)

		val light = eng101.equipment.filter(Light).head
		val hvac = eng101.equipment.filter(HVAC).head
		Assertions.assertNotNull(light)
		Assertions.assertNotNull(hvac)

		Assertions.assertEquals(1, result.courses.size)
		Assertions.assertSame(eng101, result.courses.head.slots.head.classroom)

		Assertions.assertEquals(3, result.rules.size)
		Assertions.assertSame(eng101, result.rules.get(0).classroom)
		Assertions.assertSame(light, (result.rules.get(0).actions.head as PowerAction).equipment)
		Assertions.assertSame(hvac, (result.rules.get(1).actions.head as SetHvacModeAction).equipment)
		Assertions.assertTrue(result.rules.get(2).actions.head instanceof NotifyAction)

		Assertions.assertEquals(1, result.simulations.size)
		Assertions.assertSame(eng101, result.simulations.head.classroom)

		// Verify zero EMF multiplicity or OCL validation issues
		val issues = result.validate
		Assertions.assertTrue(issues.isEmpty, '''Unexpected validation issues: «issues.map[message].join(" | ")»''')
	}

	@Test
	def void unresolvedEquipmentReferenceFailsLinking() {
		val result = parseHelper.parse('''
			campus "Engineering Building" {
				classroom ENG-101 "Engineering Building Classroom" capacity 120 floor 1 {
					light L1
				}

				rule "R-01 Broken Reference" for ENG-101 {
					when OCCUPANCY == 0 for 10 min
					then power TURN_OFF MissingDevice
				}
			}
		''')

		Assertions.assertNotNull(result)
		// Xtext uses lazy linking; validate() resolves all cross-references and collects linking errors.
		val issues = result.validate
		issues.assertHasIssueContaining("MissingDevice")
		Assertions.assertFalse(result.eResource.errors.isEmpty, "Expected unresolved reference error in resource errors")
	}

	@Test
	def void invalidModelTriggersCoreDomainConstraints() {
		val result = parseHelper.parse('''
			campus "Engineering Building Invalid" {
				classroom ENG-101 "Engineering Building Classroom" capacity -10 floor 1 {
					projector P1
					light L1
					light L1
					hvac AC1 mode OFF
					sensor OS1 type OCCUPANCY interval 0 min
					sensor OS1 type TEMPERATURE interval 5 min
				}

				classroom ENG-102 "Second Classroom" capacity 60 floor 1 {
					light L2
				}

				course CENG301 "Software Engineering" enrolled 95 {
					slot MONDAY from 540 to 660 in ENG-101
					slot TUESDAY from 720 to 660 in ENG-101
				}

				course CENG302 "Overlap Course" enrolled 30 {
					slot MONDAY from 600 to 700 in ENG-101
				}

				rule "R-01 Cross Room Action" for ENG-101 {
					when OCCUPANCY == 0 for 10 min
					then power TURN_OFF ENG-102.L2
				}

				rule "R-02 Wrong Target For HVAC" for ENG-101 {
					when OCCUPANCY > 0 and TEMPERATURE > 26.0
					then set L1 mode COOLING
				}

				rule "R-03 Missing Action" for ENG-101 {
					when OCCUPANCY_PERCENT > 90.0
				}

				simulation "Bad Sim" classroom ENG-101 start 540 duration 0 step 0
			}
		''')

		Assertions.assertNotNull(result)
		Assertions.assertTrue(result.eResource.errors.isEmpty, '''Unexpected syntax errors: «result.eResource.errors.join(", ")»''')

		val issues = result.validate
		issues.assertHasIssueContaining("DC02_PositiveCapacity")
		issues.assertHasIssueContaining("DC03_UniqueEquipmentId")
		issues.assertHasIssueContaining("DC04_UniqueSensorId")
		issues.assertHasIssueContaining("DC08_StartBeforeEnd")
		issues.assertHasIssueContaining("DC09_NoScheduleConflict")
		issues.assertHasIssueContaining("DC10_EnrollmentWithinCapacity")
		issues.assertHasIssueContaining("The feature 'actions'")
		issues.assertHasIssueContaining("DC13_ActionTargetsClassroomEquipment")
		issues.assertHasIssueContaining("DC14_SetHvacModeTargetsHvac")
		issues.assertHasIssueContaining("DC15_PositiveSimulationParams")
		issues.assertHasIssueContaining("WF03_PositiveSensorInterval")
	}

	@Test
	def void additionalUniquenessAndWellFormednessConstraints() {
		val result = parseHelper.parse('''
			campus "Well-Formedness Test" {
				classroom ENG-101 "   " capacity 50 floor 1 {
					light L1
				}
				classroom ENG-101 "Duplicate Id Room" capacity 50 floor 1 {
					light L2
				}
				classroom ENG-200 "Valid Reference Room" capacity 50 floor 2 {
					light L3
				}

				course CENG301 "   " enrolled -5 {
					slot MONDAY from 540 to 600 in ENG-200
				}
				course CENG301 "Duplicate Code Course" enrolled 10 {
					slot TUESDAY from 540 to 600 in ENG-200
				}

				rule "DupRule" for ENG-200 {
					when OCCUPANCY_PERCENT > 150.0
					then notify "   "
				}
				rule "DupRule" for ENG-200 {
					when OCCUPANCY == 0 for -5 min
					then power TURN_OFF L3
				}

				simulation "Invalid Bounds Sim" classroom ENG-200 start 540 duration 10 step 20
			}
		''')

		Assertions.assertNotNull(result)
		Assertions.assertTrue(result.eResource.errors.isEmpty, '''Unexpected syntax errors: «result.eResource.errors.join(", ")»''')

		val issues = result.validate
		issues.assertHasIssueContaining("DC01_UniqueClassroomId")
		issues.assertHasIssueContaining("WF01_UniqueRuleName")
		issues.assertHasIssueContaining("WF02_UniqueCourseCode")
		issues.assertHasIssueContaining("WF04_NonNegativeEnrollment")
		issues.assertHasIssueContaining("WF05_ValidConditionParams")
		issues.assertHasIssueContaining("WF06_ValidSimulationBounds")
		issues.assertHasIssueContaining("WF07_NonEmptyNotification")
		issues.assertHasIssueContaining("WF08_RequiredClassroomName")
		issues.assertHasIssueContaining("WF09_RequiredCourseName")
	}

	@Test
	def void generatesStandardXmiForEng101() {
		val result = parseHelper.parse('''
			campus "Engineering Building" {
				classroom ENG-101 "Engineering Building Classroom" capacity 120 floor 1 {
					projector P1
					light L1
					hvac AC1 mode OFF
					sensor OS1 type OCCUPANCY interval 5 min
					sensor TS1 type TEMPERATURE interval 5 min
					sensor IS1 type ILLUMINANCE interval 5 min
				}

				course CENG301 "Software Engineering" enrolled 95 {
					slot MONDAY from 540 to 660 in ENG-101
				}

				rule "R-01 Automatic Lighting Control" for ENG-101 {
					when OCCUPANCY == 0 for 10 min
					then power TURN_OFF L1
				}

				rule "R-02 Temperature Control" for ENG-101 {
					when OCCUPANCY > 0 and TEMPERATURE > 26.0
					then set AC1 mode COOLING
				}

				rule "R-03 Classroom Capacity Warning" for ENG-101 {
					when OCCUPANCY_PERCENT > 90.0
					then notify "Classroom occupancy is approaching its capacity limit."
				}

				simulation "ENG-101 Simulation" classroom ENG-101 start 540 duration 120 step 5
			}
		''')

		Assertions.assertNotNull(result)
		val fsa = new InMemoryFileSystemAccess()
		generator.doGenerate(result.eResource, fsa, new GeneratorContext())

		val xmiEntry = fsa.textFiles.entrySet.findFirst[key.endsWith(".xmi")]
		Assertions.assertNotNull(xmiEntry, "Expected generator to produce an .xmi file")

		val xmiText = xmiEntry.value.toString
		Assertions.assertTrue(xmiText.contains("http://www.hacettepe.edu.tr/cmp453/group26/classroom"))
		Assertions.assertTrue(xmiText.contains("CampusTwin"))
		Assertions.assertTrue(xmiText.contains("//@classrooms.0"))
		Assertions.assertTrue(xmiText.contains("//@classrooms.0/@equipment.1"))
		Assertions.assertTrue(xmiText.contains("//@classrooms.0/@equipment.2"))
		Assertions.assertFalse(xmiText.contains(".cdsl#"), "Exported XMI must not contain cross-file .cdsl# references")

		// Round-trip reload as standard EMF XMI
		val reloadedResource = new XMIResourceImpl(URI.createURI("reloaded.xmi"))
		reloadedResource.load(new ByteArrayInputStream(xmiText.getBytes(StandardCharsets.UTF_8)), null)
		val reloaded = reloadedResource.contents.head as CampusTwin
		Assertions.assertNotNull(reloaded)
		Assertions.assertEquals("Engineering Building", reloaded.name)
		Assertions.assertEquals(1, reloaded.classrooms.size)
		val eng101 = reloaded.classrooms.head
		Assertions.assertEquals("ENG-101", eng101.id)
		Assertions.assertEquals(3, eng101.equipment.size)
		Assertions.assertEquals(3, eng101.sensors.size)
		Assertions.assertSame(eng101, reloaded.courses.head.slots.head.classroom)
		Assertions.assertEquals("L1", (reloaded.rules.get(0).actions.head as PowerAction).equipment.id)
		Assertions.assertEquals("AC1", (reloaded.rules.get(1).actions.head as SetHvacModeAction).equipment.id)
		Assertions.assertSame(eng101, reloaded.simulations.head.classroom)
	}

	private def void assertHasIssueContaining(List<Issue> issues, String expectedFragment) {
		val found = issues.exists[message !== null && message.contains(expectedFragment)]
		Assertions.assertTrue(
			found,
			'''Expected validation issue containing '«expectedFragment»', but got: «issues.map[message].join(" | ")»'''
		)
	}
}
