package org.samearch.metadomain.fieldtype;

import org.samearch.metadomain.api.fieldtype.FieldType;

public abstract class AbstractIdentifiedFieldType implements FieldType {

	protected Long id;

	@Override
	public Long id() {
		return id;
	}

	@Override
	public void id(Long id) {
		this.id = id;
	}
}
