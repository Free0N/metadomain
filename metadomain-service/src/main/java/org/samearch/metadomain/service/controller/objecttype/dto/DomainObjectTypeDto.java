package org.samearch.metadomain.service.controller.objecttype.dto;

import org.samearch.metadomain.api.DomainObjectType;
import org.samearch.metadomain.service.controller.field.dto.FieldDto;

import java.util.List;
import java.util.stream.Collectors;

public record DomainObjectTypeDto(
	Long id,
	String name,
	List<FieldDto> fields
) {
	public static DomainObjectTypeDto fromObjectType(DomainObjectType objectType) {
		var fieldsDto = objectType.fields().stream()
			.map(FieldDto::fromField)
			.collect(Collectors.toList());
		return new DomainObjectTypeDto(
			objectType.id(),
			objectType.name(),
			fieldsDto
		);
	}
}
