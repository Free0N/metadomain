package org.samearch.metadomain.api.fieldtype;

import org.samearch.metadomain.api.exception.fieldtype.FieldConfigurationNameAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

public interface FieldTypeConfigManager {
	FieldTypeConfig createFieldTypeConfig(String configName, Map<String, Object> config) throws FieldConfigurationNameAlreadyInUse;
	Optional<FieldTypeConfig> getFieldTypeConfigById(Long configId);
	Optional<FieldTypeConfig> getFieldTypeConfigForField(Long fieldId);
	void setFieldTypeConfigForField(Long fieldId, FieldTypeConfig typeConfig);
	FieldTypeConfig updateFieldTypeConfig(Long configId, FieldTypeConfig typeConfig) throws FieldTypeConfigNotFound, FieldConfigurationNameAlreadyInUse;
	FieldTypeConfig removeFieldTypeConfig(FieldTypeConfig typeConfig) throws FieldTypeConfigNotFound;
	Set<FieldTypeConfig> getAll();
}
