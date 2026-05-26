package org.samearch.metadomain.service.controller.fieldtype.dto;

import java.util.Map;

public record CreateFieldTypeConfigRequest(
	String name,
	Map<String, Object> config
) {
}
