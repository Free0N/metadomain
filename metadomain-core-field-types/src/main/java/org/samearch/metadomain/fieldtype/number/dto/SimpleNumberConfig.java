package org.samearch.metadomain.fieldtype.number.dto;

import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.fieldtype.number.dao.NumberFieldConfigEntity;

import java.util.HashMap;
import java.util.Map;

public class SimpleNumberConfig implements FieldTypeConfig {

	private Long id;
	private final String name;
	private final HashMap<String, Object> args = new HashMap<>();

	public SimpleNumberConfig(String name) {
		this.name = name;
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
		return name;
	}

	@Override
	public Map<String, Object> config() {
		return new HashMap<>(args);
	}

	public void config(Map<String, Object> args) {
		this.args.clear();
		this.args.putAll(args);
	}

	public static FieldTypeConfig fromEntity(NumberFieldConfigEntity savedConfigEntity) {
		var config = new SimpleNumberConfig(savedConfigEntity.getConfigurationName());
		config.id(savedConfigEntity.getId());
		return config;
	}
}
