package org.samearch.metadomain.lib.objecttype;

import org.samearch.metadomain.api.DomainObjectType;
import org.samearch.metadomain.api.Field;

import java.util.ArrayList;
import java.util.List;

public class SimpleDomainObjectType implements DomainObjectType {

	private Long id;
	private final String name;
	private final List<Field> fields = new ArrayList<>();

	public SimpleDomainObjectType(String name) {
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
	public List<Field> fields() {
		return fields;
	}

	@Override
	public void fields(List<Field> fields) {
		this.fields.clear();
		this.fields.addAll(fields);
	}
}
