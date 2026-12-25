package cmp453.group26.classroom.dsl.scoping;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

import cmp453.group26.classroom.AutomationRule;
import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.Course;
import cmp453.group26.classroom.Equipment;
import cmp453.group26.classroom.Sensor;
import cmp453.group26.classroom.Simulation;

/**
 * Computes qualified names from domain IDs/codes so Xtext cross-references resolve
 * Classroom as "ENG-101" and Equipment/Sensor as "ENG-101.L1", "ENG-101.AC1", etc.
 */
public class ClassroomDslQualifiedNameProvider extends IQualifiedNameProvider.AbstractImpl {

	@Override
	public QualifiedName getFullyQualifiedName(EObject obj) {
		if (obj instanceof Classroom classroom) {
			return isBlank(classroom.getId()) ? null : QualifiedName.create(classroom.getId());
		}
		if (obj instanceof Equipment equipment) {
			if (isBlank(equipment.getId())) {
				return null;
			}
			if (equipment.eContainer() instanceof Classroom classroom && !isBlank(classroom.getId())) {
				return QualifiedName.create(classroom.getId(), equipment.getId());
			}
			return QualifiedName.create(equipment.getId());
		}
		if (obj instanceof Sensor sensor) {
			if (isBlank(sensor.getId())) {
				return null;
			}
			if (sensor.eContainer() instanceof Classroom classroom && !isBlank(classroom.getId())) {
				return QualifiedName.create(classroom.getId(), sensor.getId());
			}
			return QualifiedName.create(sensor.getId());
		}
		if (obj instanceof Course course) {
			return isBlank(course.getCode()) ? null : QualifiedName.create(course.getCode());
		}
		if (obj instanceof AutomationRule rule) {
			return isBlank(rule.getName()) ? null : QualifiedName.create(rule.getName());
		}
		if (obj instanceof Simulation simulation) {
			return isBlank(simulation.getName()) ? null : QualifiedName.create(simulation.getName());
		}
		return null;
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}
}
