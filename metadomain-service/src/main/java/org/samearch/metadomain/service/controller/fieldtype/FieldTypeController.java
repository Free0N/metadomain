package org.samearch.metadomain.service.controller.fieldtype;

import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.FieldTypeManager;
import org.samearch.metadomain.api.exception.fieldtype.FieldConfigurationNameAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeNotFound;
import org.samearch.metadomain.service.controller.fieldtype.dto.CreateFieldTypeConfigRequest;
import org.samearch.metadomain.service.controller.fieldtype.dto.FieldTypeConfigDto;
import org.samearch.metadomain.service.util.UriHelper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/rest/api/1/fieldType")
@RequiredArgsConstructor
public class FieldTypeController {
	private final FieldTypeManager fieldTypeManager;

	@PostMapping(path = "/{fieldTypeId:^[0-9]+$}/config")
	public ResponseEntity<FieldTypeConfigDto> createFieldTypeConfig(
		@PathVariable("fieldTypeId") Long fieldTypeId,
		@RequestBody CreateFieldTypeConfigRequest createFieldTypeConfigRequest
	)
		throws FieldTypeNotFound, FieldConfigurationNameAlreadyInUse
	{
		var fieldType = fieldTypeManager.getFieldTypeById(fieldTypeId)
			.orElseThrow(() -> new FieldTypeNotFound(fieldTypeId));
		var configName = createFieldTypeConfigRequest.name();
		var configArgs = createFieldTypeConfigRequest.config();
		var config = fieldType.configManager().createFieldTypeConfig(configName, configArgs);
		return ResponseEntity
			.created(UriHelper.forFieldTypeConfig(fieldType, config))
			.body(FieldTypeConfigDto.fromFieldTypeConfig(config));
	}

	@GetMapping(path = "/{fieldTypeId:^[0-9]+$}/config/{configId:^[0-9]+$}")
	public ResponseEntity<FieldTypeConfigDto> getFieldTypeConfig(
		@PathVariable("fieldTypeId") Long fieldTypeId,
		@PathVariable("configId") Long configId
	)
		throws FieldTypeNotFound, FieldTypeConfigNotFound
	{
		var configDto = fieldTypeManager.getFieldTypeById(fieldTypeId)
			.orElseThrow(() -> new FieldTypeNotFound(fieldTypeId))
			.configManager()
			.getFieldTypeConfigById(configId)
			.map(FieldTypeConfigDto::fromFieldTypeConfig)
			.orElseThrow(() -> new FieldTypeConfigNotFound(configId));
		return ResponseEntity
			.ok(configDto);
	}

	@GetMapping(path = "/{fieldTypeId:^[0-9]+$}/config")
	public ResponseEntity<Set<FieldTypeConfigDto>> getFieldTypeConfigs(@PathVariable("fieldTypeId") Long fieldTypeId)
		throws FieldTypeNotFound
	{
		var fieldTypeConfigsDto = fieldTypeManager.getFieldTypeById(fieldTypeId)
			.orElseThrow(() -> new FieldTypeNotFound(fieldTypeId))
			.configManager()
			.getAll()
			.stream()
			.map(FieldTypeConfigDto::fromFieldTypeConfig)
			.collect(Collectors.toSet());
		return ResponseEntity
			.ok(fieldTypeConfigsDto);
	}

	@DeleteMapping(path = "/{fieldTypeId:^[0-9]+$}/config/{configId:^[0-9]+$}")
	public ResponseEntity<FieldTypeConfigDto> removeFieldTypeConfig(
		@PathVariable("fieldTypeId") Long fieldTypeId,
		@PathVariable("configId") Long configId
	)
		throws FieldTypeConfigNotFound, FieldTypeNotFound
	{
		var field = fieldTypeManager.getFieldTypeById(fieldTypeId)
			.orElseThrow(() -> new FieldTypeNotFound(fieldTypeId));
		var configManager = field.configManager();
		var config = configManager.getFieldTypeConfigById(configId)
			.orElseThrow(() -> new FieldTypeConfigNotFound(configId));
		configManager.removeFieldTypeConfig(config);
		var configDto = FieldTypeConfigDto.fromFieldTypeConfig(config);
		return ResponseEntity
			.ok(configDto);
	}
}
