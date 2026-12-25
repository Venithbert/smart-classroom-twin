package cmp453.group26.classroom.dsl;

import com.google.inject.Injector;

import cmp453.group26.classroom.ClassroomPackage;

/**
 * Initialization support for running Xtext languages without Equinox extension registry.
 */
public class ClassroomDslStandaloneSetup extends ClassroomDslStandaloneSetupGenerated {

	public static void doSetup() {
		new ClassroomDslStandaloneSetup().createInjectorAndDoEMFRegistration();
	}

	@Override
	public Injector createInjectorAndDoEMFRegistration() {
		ClassroomPackage.eINSTANCE.eClass();
		return super.createInjectorAndDoEMFRegistration();
	}
}
