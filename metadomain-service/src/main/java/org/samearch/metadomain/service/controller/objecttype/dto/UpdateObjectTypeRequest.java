package org.samearch.metadomain.service.controller.objecttype.dto;

import java.util.List;

public record UpdateObjectTypeRequest(
	String name,
	List<Long> fieldIds
) {
}
