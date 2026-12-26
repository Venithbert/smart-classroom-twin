package cmp453.group26.classroom.dsl.scoping;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.xtext.naming.QualifiedName;
import org.eclipse.xtext.resource.EObjectDescription;
import org.eclipse.xtext.resource.IEObjectDescription;
import org.eclipse.xtext.scoping.IScope;
import org.eclipse.xtext.scoping.impl.SimpleScope;

import cmp453.group26.classroom.AutomationRule;
import cmp453.group26.classroom.Classroom;
import cmp453.group26.classroom.ClassroomPackage;
import cmp453.group26.classroom.Equipment;

/**
 * Exposes equipment of the enclosing AutomationRule's classroom by short ID (e.g. "L1", "AC1")
 * while preserving qualified names ("ENG-101.L1", "ENG-102.L1") in the parent scope so
 * DC13_ActionTargetsClassroomEquipment can still detect cross-classroom equipment references.
 */
public class ClassroomDslScopeProvider extends AbstractClassroomDslScopeProvider {

	@Override
	public IScope getScope(EObject context, EReference reference) {
		IScope parentScope = super.getScope(context, reference);

		if (reference == ClassroomPackage.Literals.DEVICE_ACTION__EQUIPMENT
				&& context.eContainer() instanceof AutomationRule rule) {
			Classroom classroom = rule.getClassroom();
			if (classroom != null && !classroom.eIsProxy()) {
				List<IEObjectDescription> localEquipment = new ArrayList<>();
				for (Equipment eq : classroom.getEquipment()) {
					if (eq.getId() != null && !eq.getId().trim().isEmpty()) {
						localEquipment.add(EObjectDescription.create(QualifiedName.create(eq.getId()), eq));
					}
				}
				return new SimpleScope(parentScope, localEquipment);
			}
		}
		return parentScope;
	}
}
