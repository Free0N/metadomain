package org.samearch.metadomain.api.exception.fieldtype;

public class FieldTypeNotFound extends FieldTypeException {
	public FieldTypeNotFound(String typeName) {
		super("Field type '" + typeName + "' not found");
	}
	public FieldTypeNotFound(Long fieldTypeId) {
		super("Field type #" + fieldTypeId + " not found");
	}
}
