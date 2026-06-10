package org.samearch.metadomain.api.exception.fieldtype;

public class FieldConfigurationNameAlreadyInUse extends FieldTypeException {
	public FieldConfigurationNameAlreadyInUse(String configName) {
		super("Field configuration name '" + configName + "' already in use");
	}
}
