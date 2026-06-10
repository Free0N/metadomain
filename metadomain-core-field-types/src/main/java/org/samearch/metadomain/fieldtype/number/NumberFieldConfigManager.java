package org.samearch.metadomain.fieldtype.number;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.exception.fieldtype.FieldConfigurationNameAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.number.dao.NumberFieldConfigEntity;
import org.samearch.metadomain.fieldtype.number.dao.NumberFieldConfigMappingEntity;
import org.samearch.metadomain.fieldtype.number.dao.NumberFieldConfigMappingRepository;
import org.samearch.metadomain.fieldtype.number.dao.NumberFieldConfigRepository;
import org.samearch.metadomain.fieldtype.number.dto.SimpleNumberConfig;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
public class NumberFieldConfigManager implements FieldTypeConfigManager {
	private final NumberFieldConfigRepository configRepository;
	private final NumberFieldConfigMappingRepository configMappingRepository;

	@Override
	@Transactional
	public FieldTypeConfig createFieldTypeConfig(String configName, Map<String, Object> config)
		throws FieldConfigurationNameAlreadyInUse
	{
		var existedConfigEntity = configRepository.findByConfigurationName(configName);
		if (existedConfigEntity.isPresent()) {
			throw new FieldConfigurationNameAlreadyInUse(configName);
		}
		var configEntity = new NumberFieldConfigEntity();
		configEntity.setConfigurationName(configName);
		var savedConfigEntity = configRepository.save(configEntity);
		return SimpleNumberConfig.fromEntity(savedConfigEntity);
	}

	@Override
	@Transactional
	public Optional<FieldTypeConfig> getFieldTypeConfigById(Long configId) {
		return configRepository.findById(configId)
			.map(SimpleNumberConfig::fromEntity);
	}

	@Override
	@Transactional
	public Optional<FieldTypeConfig> getFieldTypeConfigForField(Long fieldId) {
		return configMappingRepository.findByFieldId(fieldId)
			.map(NumberFieldConfigMappingEntity::getConfigId)
			.flatMap(this::getFieldTypeConfigById);
	}

	@Override
	@Transactional
	public void setFieldTypeConfigForField(Long fieldId, FieldTypeConfig typeConfig) {
		var mappingEntity = configMappingRepository.findByFieldId(fieldId)
			.orElseGet(() -> {
				var entity = new NumberFieldConfigMappingEntity();
				entity.setFieldId(fieldId);
				return entity;
			});
		mappingEntity.setConfigId(typeConfig.id());
	}

	@Override
	@Transactional
	public FieldTypeConfig updateFieldTypeConfig(Long configId, FieldTypeConfig typeConfig) {
		return null;
	}

	@Override
	@Transactional
	public FieldTypeConfig removeFieldTypeConfig(FieldTypeConfig typeConfig) throws FieldTypeConfigNotFound {
		return null;
	}

	@Override
	@Transactional
	public Set<FieldTypeConfig> getAll() {
		return StreamSupport.stream(configRepository.findAll().spliterator(), false)
			.map(SimpleNumberConfig::fromEntity)
			.collect(Collectors.toSet());
	}
}
