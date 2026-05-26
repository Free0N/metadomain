package org.samearch.metadomain.service.controller.fieldtype;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.FieldTypeManager;
import org.samearch.metadomain.service.controller.fieldtype.dto.FieldTypeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/rest/api/1/fieldTypes")
@RequiredArgsConstructor
public class FieldTypesController {
	private final FieldTypeManager fieldTypeManager;

	@GetMapping
	public ResponseEntity<List<FieldTypeDto>> getFieldTypes() {
		var fieldTypesDto = fieldTypeManager.getAllFieldTypes().stream()
			.map(FieldTypeDto::fromFieldType)
			.collect(Collectors.toList());
		return ResponseEntity
			.ok(fieldTypesDto);
	}
}
