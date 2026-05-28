package org.samearch.metadomain.fieldtype.text.dto;

import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.fieldtype.text.dao.TextFieldConfigEntity;

import java.util.HashMap;
import java.util.Map;

public class TextFieldConfig implements FieldTypeConfig {
	private Long id;
	private final String name;
	private Long fieldId;

	public TextFieldConfig(String name) {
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
		return new HashMap<>();
	}

	public static TextFieldConfig fromEntity(TextFieldConfigEntity entity) {
		var config = new TextFieldConfig(entity.getConfigurationName());
		config.id(entity.getId());
		return config;
	}
}
