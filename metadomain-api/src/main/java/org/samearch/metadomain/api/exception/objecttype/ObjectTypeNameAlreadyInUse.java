package org.samearch.metadomain.api.exception.objecttype;

public class ObjectTypeNameAlreadyInUse extends ObjectTypeException {
	public ObjectTypeNameAlreadyInUse(String objectTypeName) {
		super("Object type name '" + objectTypeName + "' already in use");
	}
}
