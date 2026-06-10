package org.samearch.metadomain.service.util;

import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.DomainObjectType;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.fieldtype.FieldType;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.IdentitifedObject;
import org.samearch.metadomain.service.controller.domainobject.DomainObjectController;
import org.samearch.metadomain.service.controller.field.FieldController;
import org.samearch.metadomain.service.controller.fieldtype.FieldTypeController;
import org.samearch.metadomain.service.controller.objecttype.DomainObjectTypeController;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import java.net.URI;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UriHelper {
	public static URI forField(Field field) {
		return uriForIdentifiedObject(FieldController.class, "getFieldById", field);
	}

	public static URI forDomainObject(DomainObject domainObject) {
		return uriForIdentifiedObject(DomainObjectController.class, "getObjectById", domainObject);
	}

	public static URI forFieldTypeConfig(FieldType fieldType, FieldTypeConfig fieldTypeConfig) {
		return uriForIdentifiedObject(FieldTypeController.class, "getFieldTypeConfig", fieldType, fieldTypeConfig);
	}

	public static URI forObjectType(DomainObjectType objectType) {
		return uriForIdentifiedObject(DomainObjectTypeController.class, "getObjectTypeById", objectType);
	}

	private static URI uriForIdentifiedObject(Class<?> controllerClass, String methodName, IdentitifedObject... objects) {
		var objectIds = Arrays.stream(objects)
			.map(IdentitifedObject::id)
			.collect(Collectors.toSet())
			.toArray(new Long[]{});
		return uriOrNull(objects, o ->
			MvcUriComponentsBuilder
				.fromMethodName(controllerClass, methodName, (Object[]) objectIds)
				.build()
				.toUri()
		);
	}

	private static <SourceObjectClass> URI uriOrNull(SourceObjectClass o, Function<SourceObjectClass, URI> uriSupplier) {
		if (o == null) {
			return null;
		} else {
			return uriSupplier.apply(o);
		}
	}
}
