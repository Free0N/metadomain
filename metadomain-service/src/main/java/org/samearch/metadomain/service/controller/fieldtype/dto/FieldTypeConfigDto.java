package org.samearch.metadomain.service.controller.fieldtype.dto;

import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;

import java.util.Map;

public record FieldTypeConfigDto(
	Long id,
	String name,
	Map<String, Object> config
) {
	public static FieldTypeConfigDto fromFieldTypeConfig(FieldTypeConfig config) {
		return new FieldTypeConfigDto(
			config.id(),
			config.name(),
			config.config()
		);
	}
}
