package cmp453.group26.classroom.dsl.generator

import cmp453.group26.classroom.CampusTwin
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.util.HashMap
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.util.EcoreUtil
import org.eclipse.emf.ecore.xmi.XMLResource
import org.eclipse.emf.ecore.xmi.impl.XMIResourceImpl
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext

/**
 * Exports valid .cdsl models to standard EMF XMI (.xmi) conforming to classroom.ecore.
 */
class ClassroomDslGenerator extends AbstractGenerator {

	override void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
		if (resource === null || resource.contents.isEmpty) {
			return
		}
		val root = resource.contents.head
		if (!(root instanceof CampusTwin)) {
			return
		}

		// Resolve all lazy Xtext cross-references before checking linking errors and copying
		EcoreUtil.resolveAll(resource)
		if (!resource.errors.isEmpty) {
			return
		}

		val rawName = resource.URI?.trimFileExtension?.lastSegment
		val baseName = if (rawName.nullOrEmpty) "model" else rawName
		val xmiFileName = baseName + ".xmi"

		// Copy root so the live Xtext resource is never mutated and internal refs stay relative (//@classrooms.0)
		val copiedRoot = EcoreUtil.copy(root)
		val xmiResource = new XMIResourceImpl(URI.createURI(xmiFileName))
		xmiResource.contents.add(copiedRoot)

		val options = new HashMap<Object, Object>()
		options.put(XMLResource.OPTION_ENCODING, "UTF-8")

		val out = new ByteArrayOutputStream()
		try {
			xmiResource.save(out, options)
		} catch (IOException e) {
			throw new RuntimeException("Failed to export XMI file: " + xmiFileName, e)
		}

		fsa.generateFile(xmiFileName, out.toString(StandardCharsets.UTF_8))
	}
}
