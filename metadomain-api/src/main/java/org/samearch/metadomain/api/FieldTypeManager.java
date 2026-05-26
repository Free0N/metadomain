package org.samearch.metadomain.api;

import org.samearch.metadomain.api.fieldtype.FieldType;

import java.util.List;
import java.util.Optional;

public interface FieldTypeManager {
	List<FieldType> getAllFieldTypes();
	Optional<FieldType> getFieldTypeByClassName(String fieldTypeClassName);
	Optional<FieldType> getFieldTypeById(Long fieldTypeId);
}
