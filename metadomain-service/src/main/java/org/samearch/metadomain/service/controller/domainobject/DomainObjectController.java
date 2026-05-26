package org.samearch.metadomain.service.controller.domainobject;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.DomainObjectManager;
import org.samearch.metadomain.api.exception.domainobject.DomainObjectNotFound;
import org.samearch.metadomain.api.exception.field.FieldNotConfigured;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.exception.objecttype.ObjectTypeNotFound;
import org.samearch.metadomain.service.controller.domainobject.dto.CreateDomainObjectRequest;
import org.samearch.metadomain.service.controller.domainobject.dto.DomainObjectDto;
import org.samearch.metadomain.service.controller.domainobject.dto.UpdateDomainObjectRequest;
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
@RequestMapping(path = "/rest/api/1/object")
@RequiredArgsConstructor
public class DomainObjectController {
	private final DomainObjectManager objectManager;

	@PostMapping
	public ResponseEntity<DomainObjectDto> createObject(@RequestBody CreateDomainObjectRequest createDomainObjectRequest)
		throws ObjectTypeNotFound, FieldNotFound, FieldNotConfigured, IncompatibleValueType
	{
		var typeId = createDomainObjectRequest.typeId();
		var fieldValues = createDomainObjectRequest.fieldValues();
		var createdObject = objectManager.createObject(typeId, fieldValues);
		return ResponseEntity
			.created(UriHelper.forDomainObject(createdObject))
			.body(DomainObjectDto.fromObject(createdObject));
	}

	@GetMapping(path = "/{domainObjectId:^[0-9]+$}")
	public ResponseEntity<DomainObjectDto> getObjectById(@PathVariable("domainObjectId") Long domainObjectId)
		throws DomainObjectNotFound, ObjectTypeNotFound, FieldNotConfigured, IncompatibleValueType, FieldNotFound
	{
		var domainObject = objectManager.getObjectById(domainObjectId)
			.orElseThrow(() -> new DomainObjectNotFound(domainObjectId));
		return ResponseEntity
			.ok(DomainObjectDto.fromObject(domainObject));
	}

	@PutMapping(path = "/{domainObjectId:^[0-9]+$}")
	public ResponseEntity<DomainObjectDto> updateObject(
		@PathVariable("domainObjectId") Long domainObjectId,
		@RequestBody UpdateDomainObjectRequest updateDomainObjectRequest
	)
		throws DomainObjectNotFound, ObjectTypeNotFound, IncompatibleValueType, FieldTypeConfigNotFound
	{
		var typeId = updateDomainObjectRequest.typeId();
		var fieldValues = updateDomainObjectRequest.fieldValues();
		var updatedDomainObject = objectManager.updateObjectType(domainObjectId, typeId, fieldValues);
		return ResponseEntity
			.ok(DomainObjectDto.fromObject(updatedDomainObject));
	}

	@DeleteMapping(path = "/{domainObjectId:^[0-9]+$}")
	public ResponseEntity<DomainObjectDto> deleteObject(@PathVariable("domainObjectId") Long domainObjectId)
		throws DomainObjectNotFound, ObjectTypeNotFound
	{
		var domainObject = objectManager.deleteObject(domainObjectId);
		return ResponseEntity
			.ok(DomainObjectDto.fromObject(domainObject));
	}
}
