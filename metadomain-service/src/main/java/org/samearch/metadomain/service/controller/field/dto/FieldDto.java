package org.samearch.metadomain.service.controller.field.dto;

import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.service.controller.fieldtype.dto.FieldTypeDto;

public record FieldDto(
	Long id,
	String name,
	FieldTypeDto type
) {
	public static FieldDto fromField(Field field) {
		return new FieldDto(
			field.id(),
			field.name(),
			FieldTypeDto.fromFieldType(field.type())
		);
	}
}
