package org.samearch.metadomain.service.controller.objecttype;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.DomainObjectTypeManager;
import org.samearch.metadomain.api.exception.domainobject.DomainObjectNotFound;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNameAlreadyInUse;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;
import org.samearch.metadomain.service.controller.objecttype.dto.CreateObjectTypeRequest;
import org.samearch.metadomain.service.controller.objecttype.dto.DomainObjectTypeDto;
import org.samearch.metadomain.service.controller.objecttype.dto.UpdateObjectTypeRequest;
import org.samearch.metadomain.service.util.UriHelper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/rest/api/1/objectType")
@RequiredArgsConstructor
public class DomainObjectTypeController {
	private final DomainObjectTypeManager objectTypeManager;

	@PostMapping
	public ResponseEntity<DomainObjectTypeDto> createObjectType(@RequestBody CreateObjectTypeRequest createObjectTypeRequest)
		throws ObjectTypeNameAlreadyInUse
	{
		var createdObjectType = objectTypeManager.createObjectType(createObjectTypeRequest.name());
		return ResponseEntity
			.created(UriHelper.forObjectType(createdObjectType))
			.body(DomainObjectTypeDto.fromObjectType(createdObjectType));
	}

	@GetMapping(path = "/{objectTypeId:^[0-9]+$}")
	public ResponseEntity<DomainObjectTypeDto> getObjectTypeById(@PathVariable("objectTypeId") Long objectTypeId)
		throws ObjectTypeNotFound
	{
		var objectType = objectTypeManager.getObjectTypeById(objectTypeId)
			.orElseThrow(() -> new ObjectTypeNotFound(objectTypeId));
		return ResponseEntity
			.ok(DomainObjectTypeDto.fromObjectType(objectType));
	}

	@PutMapping(path = "/{objectTypeId:^[0-9]+$}")
	public ResponseEntity<DomainObjectTypeDto> updateObjectType(
		@PathVariable("objectTypeId") Long objectTypeId,
		@RequestBody UpdateObjectTypeRequest updateObjectTypeRequest
	)
		throws ObjectTypeNameAlreadyInUse, FieldNotFound, DomainObjectNotFound, ObjectTypeNotFound
	{
		var typeName = updateObjectTypeRequest.name();
		var fieldIds = updateObjectTypeRequest.fieldIds();
		var updatedObjectType = objectTypeManager.updateObjectType(objectTypeId, typeName, fieldIds);
		return ResponseEntity
			.ok(DomainObjectTypeDto.fromObjectType(updatedObjectType));
	}

	@DeleteMapping(path = "/{objectTypeId:^[0-9]+$}")
	public ResponseEntity<DomainObjectTypeDto> deleteObjectType(@PathVariable("objectTypeId") Long objectTypeId)
		throws ObjectTypeNotFound
	{
		var deletedObjectType = objectTypeManager.deleteObjectType(objectTypeId);
		return ResponseEntity
			.ok(DomainObjectTypeDto.fromObjectType(deletedObjectType));
	}
}
