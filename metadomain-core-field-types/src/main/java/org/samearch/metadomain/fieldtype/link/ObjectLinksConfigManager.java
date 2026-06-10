package org.samearch.metadomain.fieldtype.link;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.samearch.metadomain.api.exception.fieldtype.FieldConfigurationNameAlreadyInUse;
import org.samearch.metadomain.api.exception.fieldtype.FieldTypeConfigNotFound;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkConfigEntity;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkConfigMappingRepository;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkConfigRepository;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkMappingEntity;
import org.samearch.metadomain.fieldtype.link.dto.SimpleObjectLinkConfig;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
public class ObjectLinksConfigManager implements FieldTypeConfigManager {
	private final DomainObjectLinkConfigRepository configRepository;
	private final DomainObjectLinkConfigMappingRepository configMappingRepository;

	@Override
	@Transactional
	public FieldTypeConfig createFieldTypeConfig(String configName, Map<String, Object> config)
		throws FieldConfigurationNameAlreadyInUse
	{
		var existedConfig = configRepository.findByConfigurationName(configName);
		if (existedConfig.isPresent()) {
			throw new FieldConfigurationNameAlreadyInUse(configName);
		}
		var configEntity = new DomainObjectLinkConfigEntity();
		configEntity.setConfigurationName(configName);
		var savedConfigEntity = configRepository.save(configEntity);
		return SimpleObjectLinkConfig.fromEntity(savedConfigEntity);
	}

	@Override
	@Transactional
	public Optional<FieldTypeConfig> getFieldTypeConfigById(Long configId) {
		return configId != null
			? configRepository.findById(configId)
				.map(SimpleObjectLinkConfig::fromEntity)
			: Optional.empty();
	}

	@Override
	@Transactional
	public Optional<FieldTypeConfig> getFieldTypeConfigForField(Long fieldId) {
		return fieldId != null
			? configMappingRepository.findByFieldId(fieldId)
				.map(DomainObjectLinkMappingEntity::getFieldId)
				.flatMap(this::getFieldTypeConfigById)
			: Optional.empty();
	}

	@Override
	@Transactional
	public void setFieldTypeConfigForField(Long fieldId, FieldTypeConfig typeConfig) {
		if (fieldId == null || typeConfig == null || typeConfig.id() == null) {
			return;
		}
		var mappingEntity = configMappingRepository.findByFieldId(fieldId)
			.orElseGet(() -> {
				var entity = new DomainObjectLinkMappingEntity();
				entity.setFieldId(fieldId);
				return entity;
			});
		mappingEntity.setConfigId(typeConfig.id());
		configMappingRepository.save(mappingEntity);
	}

	@Override
	public FieldTypeConfig updateFieldTypeConfig(Long configId, FieldTypeConfig typeConfig)
		throws FieldTypeConfigNotFound, FieldConfigurationNameAlreadyInUse
	{
		if (configId == null || typeConfig == null || typeConfig.id() == null) {
			return null;
		}
		var configEntity = configRepository.findById(configId)
			.orElseThrow(() -> new FieldTypeConfigNotFound(configId));
		var existedConfigWithName = configRepository.findByConfigurationName(typeConfig.name())
			.orElse(null);
		if (existedConfigWithName != null && !Objects.equals(existedConfigWithName.getId(), configId)) {
			throw new FieldConfigurationNameAlreadyInUse(typeConfig.name());
		}
		configEntity.setConfigurationName(typeConfig.name());
		var savedConfig = configRepository.save(configEntity);
		return SimpleObjectLinkConfig.fromEntity(savedConfig);
	}

	@Override
	@Transactional
	public FieldTypeConfig removeFieldTypeConfig(FieldTypeConfig typeConfig) throws FieldTypeConfigNotFound {
		var configEntity = configRepository.findById(typeConfig.id())
			.orElseThrow(() -> new FieldTypeConfigNotFound(typeConfig.id()));
		var config = SimpleObjectLinkConfig.fromEntity(configEntity);
		configRepository.delete(configEntity);
		return config;
	}

	@Override
	public Set<FieldTypeConfig> getAll() {
		return StreamSupport.stream(configRepository.findAll().spliterator(), false)
			.map(SimpleObjectLinkConfig::fromEntity)
			.collect(Collectors.toSet());
	}
}
