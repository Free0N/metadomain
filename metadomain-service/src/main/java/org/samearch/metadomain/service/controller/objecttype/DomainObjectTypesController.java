package org.samearch.metadomain.service.controller.objecttype;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.DomainObjectTypeManager;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;
import org.samearch.metadomain.service.controller.objecttype.dto.DomainObjectTypeDto;
import org.samearch.util.service.api.dto.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

	@GetMapping(path = "/byName/{objectTypeName}")
	public ResponseEntity<DomainObjectTypeDto> getObjectTypeByName(@PathVariable("objectTypeName") String objectTypeName)
		throws ObjectTypeNotFound
	{
		var objectType = objectTypeManager.getObjectTypeByName(objectTypeName)
			.orElseThrow(() -> new ObjectTypeNotFound(objectTypeName));
		return ResponseEntity
			.ok(DomainObjectTypeDto.fromObjectType(objectType));
	}

	@ExceptionHandler(ObjectTypeNotFound.class)
	public ResponseEntity<ErrorMessage> onObjectTypeNotFound(ObjectTypeNotFound e) {
		return ResponseEntity
			.status(HttpStatus.NOT_FOUND)
			.body(new ErrorMessage(e.getMessage()));
	}
}
