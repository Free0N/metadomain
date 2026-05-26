package org.samearch.metadomain.service.controller.domainobject.dto;

import java.util.Map;

public record CreateDomainObjectRequest(
	Long typeId,
	Map<Long, Object> fieldValues
) {
}
