package cmp453.group26.classroom.dsl;

import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.validation.CompositeEValidator;

import com.google.inject.Binder;
import com.google.inject.name.Names;

import cmp453.group26.classroom.dsl.scoping.ClassroomDslQualifiedNameProvider;

/**
 * Use this class to register components to be used at runtime / without the Equinox extension registry.
 */
public class ClassroomDslRuntimeModule extends AbstractClassroomDslRuntimeModule {

	@Override
	public void configure(Binder binder) {
		super.configure(binder);
		// ClassroomValidator already extends EObjectValidator; avoid duplicate multiplicity diagnostics.
		binder.bind(Boolean.class)
			.annotatedWith(Names.named(CompositeEValidator.USE_EOBJECT_VALIDATOR))
			.toInstance(false);
	}

	@Override
	public Class<? extends IQualifiedNameProvider> bindIQualifiedNameProvider() {
		return ClassroomDslQualifiedNameProvider.class;
	}
}
