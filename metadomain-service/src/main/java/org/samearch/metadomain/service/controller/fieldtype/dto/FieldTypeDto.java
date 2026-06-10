package org.samearch.metadomain.service.controller.fieldtype.dto;

import org.samearch.metadomain.api.fieldtype.FieldType;

public record FieldTypeDto(
	Long id,
	String name
) {
	public static FieldTypeDto fromFieldType(FieldType fieldType) {
		return fieldType != null
			? new FieldTypeDto(fieldType.id(), fieldType.name())
			: null;
	}
}
