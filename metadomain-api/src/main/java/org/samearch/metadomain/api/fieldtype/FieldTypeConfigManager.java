package org.samearch.metadomain.api.fieldtype;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

public interface FieldTypeConfigManager {
	FieldTypeConfig createFieldTypeConfig(String configName, Map<String, Object> config);
	Optional<FieldTypeConfig> getFieldTypeConfigById(Long configId);
	Optional<FieldTypeConfig> getFieldTypeConfigForField(Long fieldId);
	void setFieldTypeConfigForField(Long fieldId, FieldTypeConfig typeConfig);
	FieldTypeConfig updateFieldTypeConfig(Long configId, FieldTypeConfig typeConfig);
	FieldTypeConfig removeFieldTypeConfig(FieldTypeConfig typeConfig);
	Set<FieldTypeConfig> getAll();
}
