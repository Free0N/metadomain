package org.samearch.metadomain.api;

import org.samearch.metadomain.api.exception.field.FieldNameAlreadyInUse;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.field.FieldTypeConfigurationAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeNotFound;

import java.util.List;
import java.util.Optional;

public interface FieldManager {
	Optional<Field> getFieldById(Long fieldId);
	Field createField(String name) throws FieldNameAlreadyInUse;
	Field updateField(Long fieldId, String name, Long fieldTypeId, Long fieldTypeConfiguration)
		throws FieldNotFound, FieldNameAlreadyInUse, FieldTypeConfigNotFound, FieldTypeConfigurationAlreadyInUse, FieldTypeNotFound;
	Field delete(Long fieldId) throws FieldNotFound;
	List<Field> getAll();
	Optional<Field> getFieldByName(String fieldName);
}
