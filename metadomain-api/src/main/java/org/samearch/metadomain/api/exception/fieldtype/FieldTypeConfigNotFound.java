package org.samearch.metadomain.api.exception.fieldtype;

public class FieldTypeConfigNotFound extends FieldTypeException {
	public FieldTypeConfigNotFound(Long fieldTypeConfigurationId) {
		super("Field type configuration #" + fieldTypeConfigurationId + " not found");
	}
	public FieldTypeConfigNotFound(String message) {
		super(message);
	}
}
