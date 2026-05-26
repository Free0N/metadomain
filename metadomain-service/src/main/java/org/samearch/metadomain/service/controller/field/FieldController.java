package org.samearch.metadomain.service.controller.field;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.FieldManager;
import org.samearch.metadomain.api.exception.field.FieldNameAlreadyInUse;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.api.exception.field.FieldTypeConfigurationAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeNotFound;
import org.samearch.metadomain.service.controller.field.dto.CreateFieldRequest;
import org.samearch.metadomain.service.controller.field.dto.FieldDto;
import org.samearch.metadomain.service.controller.field.dto.UpdateFieldRequest;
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
@RequestMapping(path = "/rest/api/1/field")
@RequiredArgsConstructor
public class FieldController {
	private final FieldManager fieldManager;

	@PostMapping
	public ResponseEntity<FieldDto> createField(@RequestBody CreateFieldRequest createFieldRequest)
		throws FieldNameAlreadyInUse
	{
		var createdField = fieldManager.createField(createFieldRequest.name());
		return ResponseEntity
			.created(UriHelper.forField(createdField))
			.body(FieldDto.fromField(createdField));
	}

	@GetMapping(path = "/{fieldId:^[0-9]+$}")
	public ResponseEntity<FieldDto> getFieldById(@PathVariable("fieldId") Long fieldId)
		throws FieldNotFound
	{
		var field = fieldManager.getFieldById(fieldId)
			.orElseThrow(() -> new FieldNotFound(fieldId));
		return ResponseEntity
			.ok(FieldDto.fromField(field));
	}

	@PutMapping(path = "/{fieldId:^[0-9]+$}")
	public ResponseEntity<FieldDto> updateField(
		@PathVariable("fieldId") Long fieldId,
		@RequestBody UpdateFieldRequest updateFieldRequest
	)
		throws FieldNameAlreadyInUse, FieldNotFound, FieldTypeConfigNotFound, FieldTypeNotFound, FieldTypeConfigurationAlreadyInUse
	{
		var name = updateFieldRequest.name();
		var typeId = updateFieldRequest.typeId();
		var typeConfiguration = updateFieldRequest.fieldTypeConfigurationId();
		var updatedField = fieldManager.updateField(fieldId, name, typeId, typeConfiguration);
		return ResponseEntity
			.ok(FieldDto.fromField(updatedField));
	}

	@DeleteMapping(path = "/{fieldId:^[0-9]+$}")
	public ResponseEntity<FieldDto> deleteField(@PathVariable("fieldId") Long fieldId) throws FieldNotFound {
		var removedField = fieldManager.delete(fieldId);
		return ResponseEntity
			.ok(FieldDto.fromField(removedField));
	}
}
