package org.samearch.metadomain.api.exception.field;

public class FieldNameAlreadyInUse extends FieldException {
	public FieldNameAlreadyInUse(String fieldName) {
		super("Field name '" + fieldName + "' already in use");
	}
}
