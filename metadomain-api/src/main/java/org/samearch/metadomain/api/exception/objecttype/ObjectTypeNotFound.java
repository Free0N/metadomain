package org.samearch.metadomain.api.exception.objecttype;

public class ObjectTypeNotFound extends ObjectTypeException {
	public ObjectTypeNotFound(Long objectTypeId) {
		super("Object type #" + objectTypeId + " not found");
	}
}
