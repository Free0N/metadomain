package org.samearch.metadomain.fieldtype.text;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.exception.fieldtype.FieldConfigurationNameAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldConfigMappingEntity;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldConfigEntity;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldConfigMappingRepository;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldConfigRepository;
import org.samearch.metadomain.fieldtype.text.dto.TextFieldConfig;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
public class TextFieldConfigManager implements FieldTypeConfigManager {

	private final TextFieldConfigRepository configRepository;
	private final TextFieldConfigMappingRepository fieldConfigMappingRepository;

	@Override
	@Transactional
	public FieldTypeConfig createFieldTypeConfig(String configName, Map<String, Object> config)
		throws FieldConfigurationNameAlreadyInUse
	{
		if (getConfigIdByName(configName) != null) {
			throw new FieldConfigurationNameAlreadyInUse(configName);
		}
		var configEntity = new TextFieldConfigEntity();
		configEntity.setConfigurationName(configName);
		var savedConfigEntity = configRepository.save(configEntity);
		return TextFieldConfig.fromEntity(savedConfigEntity);
	}

	@Override
	@Transactional
	public Optional<FieldTypeConfig> getFieldTypeConfigById(Long configId) {
		return configRepository.findById(configId)
			.map(TextFieldConfig::fromEntity);
	}

	@Override
	@Transactional
	public Optional<FieldTypeConfig> getFieldTypeConfigForField(Long fieldId) {
		var configMappingEntityHolder = fieldConfigMappingRepository.findByFieldId(fieldId);
		if (configMappingEntityHolder.isEmpty()) {
			return Optional.empty();
		}
		var configId = configMappingEntityHolder.get().getConfigId();
		return getFieldTypeConfigById(configId);
	}

	@Override
	public void setFieldTypeConfigForField(Long fieldId, FieldTypeConfig typeConfig) {
		var configMappingEntity = new TextFieldConfigMappingEntity();
		configMappingEntity.setFieldId(fieldId);
		configMappingEntity.setConfigId(typeConfig.id());
		fieldConfigMappingRepository.save(configMappingEntity);
	}

	@Override
	@Transactional
	public FieldTypeConfig updateFieldTypeConfig(Long configId, FieldTypeConfig typeConfig) {
		return null;
	}

	@Override
	@Transactional
	public FieldTypeConfig removeFieldTypeConfig(FieldTypeConfig typeConfig) throws FieldTypeConfigNotFound {
		var configEntity = configRepository.findById(typeConfig.id())
			.orElseThrow(() -> new FieldTypeConfigNotFound(typeConfig.id()));
		var config = TextFieldConfig.fromEntity(configEntity);
		configRepository.delete(configEntity);
		return config;
	}

	@Override
	@Transactional
	public Set<FieldTypeConfig> getAll() {
		return StreamSupport.stream(configRepository.findAll().spliterator(), false)
			.map(TextFieldConfig::fromEntity)
			.collect(Collectors.toSet());
	}

	private Long getConfigIdByName(String configName) {
		return configRepository.findByConfigurationName(configName)
			.map(TextFieldConfigEntity::getId)
			.orElse(null);
	}
}
