package org.samearch.metadomain.service.controller.field.dto;

public record UpdateFieldRequest(
	String name,
	Long typeId,
	Long fieldTypeConfigurationId
) {
}
