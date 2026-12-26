package cmp453.group26.classroom.dsl.generator;

import cmp453.group26.classroom.CampusTwin;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceImpl;
import org.eclipse.xtext.generator.AbstractGenerator;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.StringExtensions;

/**
 * Exports valid .cdsl models to standard EMF XMI (.xmi) conforming to classroom.ecore.
 */
@SuppressWarnings("all")
public class ClassroomDslGenerator extends AbstractGenerator {
  @Override
  public void doGenerate(final Resource resource, final IFileSystemAccess2 fsa, final IGeneratorContext context) {
    if (((resource == null) || resource.getContents().isEmpty())) {
      return;
    }
    final EObject root = IterableExtensions.<EObject>head(resource.getContents());
    if ((!(root instanceof CampusTwin))) {
      return;
    }
    EcoreUtil.resolveAll(resource);
    boolean _isEmpty = resource.getErrors().isEmpty();
    boolean _not = (!_isEmpty);
    if (_not) {
      return;
    }
    URI _uRI = resource.getURI();
    URI _trimFileExtension = null;
    if (_uRI!=null) {
      _trimFileExtension=_uRI.trimFileExtension();
    }
    String _lastSegment = null;
    if (_trimFileExtension!=null) {
      _lastSegment=_trimFileExtension.lastSegment();
    }
    final String rawName = _lastSegment;
    String _xifexpression = null;
    boolean _isNullOrEmpty = StringExtensions.isNullOrEmpty(rawName);
    if (_isNullOrEmpty) {
      _xifexpression = "model";
    } else {
      _xifexpression = rawName;
    }
    final String baseName = _xifexpression;
    final String xmiFileName = (baseName + ".xmi");
    final EObject copiedRoot = EcoreUtil.<EObject>copy(root);
    URI _createURI = URI.createURI(xmiFileName);
    final XMIResourceImpl xmiResource = new XMIResourceImpl(_createURI);
    xmiResource.getContents().add(copiedRoot);
    final HashMap<Object, Object> options = new HashMap<Object, Object>();
    options.put(XMLResource.OPTION_ENCODING, "UTF-8");
    final ByteArrayOutputStream out = new ByteArrayOutputStream();
    try {
      xmiResource.save(out, options);
    } catch (final Throwable _t) {
      if (_t instanceof IOException) {
        final IOException e = (IOException)_t;
        throw new RuntimeException(("Failed to export XMI file: " + xmiFileName), e);
      } else {
        throw Exceptions.sneakyThrow(_t);
      }
    }
    fsa.generateFile(xmiFileName, out.toString(StandardCharsets.UTF_8));
  }
}
