package org.samearch.metadomain.service.controller.field;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.FieldManager;
import org.samearch.metadomain.api.exception.field.FieldNotFound;
import org.samearch.metadomain.service.controller.field.dto.FieldDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/1/fields")
@RequiredArgsConstructor
public class FieldsController {

	private final FieldManager fieldManager;

	@GetMapping
	public ResponseEntity<List<FieldDto>> getAllFields() {
		var fieldDtos = fieldManager.getAll().stream()
			.map(FieldDto::fromField)
			.toList();
		return ResponseEntity
			.ok(fieldDtos);
	}

	@GetMapping(path = "/byName/{fieldName}")
	public ResponseEntity<FieldDto> getFieldByName(@PathVariable("fieldName") String fieldName)
		throws FieldNotFound
	{
		var field = fieldManager.getFieldByName(fieldName)
			.orElseThrow(() -> new FieldNotFound(fieldName));
		return ResponseEntity
			.ok(FieldDto.fromField(field));
	}
}
