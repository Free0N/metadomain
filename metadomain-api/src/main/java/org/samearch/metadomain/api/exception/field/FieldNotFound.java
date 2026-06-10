package org.samearch.metadomain.api.exception.field;

public class FieldNotFound extends FieldException {
	public FieldNotFound(Long fieldId) {
		super("Field #" + fieldId + " not found");
	}
	public FieldNotFound(String fieldName) {
		super("Field '" + fieldName + "' not found");
	}
}
