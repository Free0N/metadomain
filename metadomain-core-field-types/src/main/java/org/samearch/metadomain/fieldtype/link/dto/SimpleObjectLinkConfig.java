package org.samearch.metadomain.fieldtype.link.dto;

import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.fieldtype.link.dao.DomainObjectLinkConfigEntity;

import java.util.HashMap;
import java.util.Map;

public class SimpleObjectLinkConfig implements FieldTypeConfig {

	private Long id;
	private final String configName;

	public SimpleObjectLinkConfig(String configName) {
		this.configName = configName;
	}

	@Override
	public Long id() {
		return id;
	}

	@Override
	public void id(Long id) {
		this.id = id;
	}

	@Override
	public String name() {
		return configName;
	}

	@Override
	public Map<String, Object> config() {
		return new HashMap<>();
	}

	public static FieldTypeConfig fromEntity(DomainObjectLinkConfigEntity configEntity) {
		var config = new SimpleObjectLinkConfig(configEntity.getConfigurationName());
		config.id(config.id());
		return config;
	}
}
