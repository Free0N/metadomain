package org.samearch.metadomain.lib.domainobject;

import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.DomainObjectType;

import java.util.HashMap;
import java.util.Map;

public class SimpleDomainObject implements DomainObject {

	private Long id;
	private DomainObjectType type;
	private final Map<Long, Object> fieldValues = new HashMap<>();

	@Override
	public Long id() {
		return id;
	}

	@Override
	public void id(Long id) {
		this.id = id;
	}

	@Override
	public DomainObjectType type() {
		return type;
	}

	@Override
	public void type(DomainObjectType type) {
		this.type = type;
	}

	@Override
	public Map<Long, Object> fieldValues() {
		return new HashMap<>(fieldValues);
	}

	@Override
	public void fieldValues(Map<Long, Object> fieldValues) {
		this.fieldValues.clear();
		this.fieldValues.putAll(fieldValues);
	}
}
