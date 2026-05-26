package org.samearch.metadomain.service.controller.domainobject.dto;

import org.samearch.metadomain.api.DomainObject;

import java.util.HashMap;
import java.util.Map;

public record DomainObjectDto(
	Long id,
	Long typeId,
	Map<Long, Object> fieldValues
) {
	public static DomainObjectDto fromObject(DomainObject domainObject) {
		var fieldValues = new HashMap<Long, Object>();
		domainObject.type().fields().forEach(field -> {
			var fieldValue = field.type().getValue(domainObject, field);
			fieldValues.put(field.id(), fieldValue);
		});
		return new DomainObjectDto(
			domainObject.id(),
			domainObject.type().id(),
			fieldValues
		);
	}
}
