package cmp453.group26.classroom.dsl.validation;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EPackage;

import cmp453.group26.classroom.ClassroomPackage;

/**
 * Connects Xtext validation to ClassroomPackage so EMF structural checks and
 * all 21 compiled OCL invariants in ClassroomValidator run live in the .cdsl editor.
 */
public class ClassroomDslValidator extends AbstractClassroomDslValidator {

	@Override
	protected List<EPackage> getEPackages() {
		List<EPackage> result = new ArrayList<>();
		result.add(ClassroomPackage.eINSTANCE);
		return result;
	}
}
