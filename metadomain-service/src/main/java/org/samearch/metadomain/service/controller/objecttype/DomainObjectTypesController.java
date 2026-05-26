package org.samearch.metadomain.service.controller.objecttype;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.DomainObjectTypeManager;
import org.samearch.metadomain.service.controller.objecttype.dto.DomainObjectTypeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/rest/api/1/objectTypes")
@RequiredArgsConstructor
public class DomainObjectTypesController {
	private final DomainObjectTypeManager objectTypeManager;

	@GetMapping
	public ResponseEntity<Set<DomainObjectTypeDto>> getObjectTypes() {
		var objectTypeDtos = objectTypeManager.getAll().stream()
			.map(DomainObjectTypeDto::fromObjectType)
			.collect(Collectors.toSet());
		return ResponseEntity
			.ok(objectTypeDtos);
	}
}
