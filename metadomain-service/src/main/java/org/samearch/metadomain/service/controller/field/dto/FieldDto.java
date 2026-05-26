package org.samearch.metadomain.service.controller.field.dto;

import org.samearch.metadomain.api.Field;

public record FieldDto(
	Long id,
	String name
) {
	public static FieldDto fromField(Field field) {
		return new FieldDto(
			field.id(),
			field.name()
		);
	}
}
