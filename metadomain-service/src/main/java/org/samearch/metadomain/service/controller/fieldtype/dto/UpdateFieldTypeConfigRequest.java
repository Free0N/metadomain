package org.samearch.metadomain.service.controller.fieldtype.dto;

import java.util.Map;

public record UpdateFieldTypeConfigRequest(
	String name,
	Long fieldTypeId,
	Map<String, Object> config
) {
}
