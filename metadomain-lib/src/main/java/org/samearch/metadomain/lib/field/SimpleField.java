package org.samearch.metadomain.lib.field;

import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.fieldtype.FieldType;

import java.util.Objects;

public final class SimpleField implements Field {

	private Long id;
	private final String name;
	private final FieldType type;

	public SimpleField(
		Long id,
		String name,
		FieldType type
	)
	{
		this.id = id;
		this.name = name;
		this.type = type;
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
	public FieldType type() {
		return type;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof SimpleField that)) return false;

		if (!Objects.equals(id, that.id)) return false;
		if (!Objects.equals(name, that.name)) return false;
		return Objects.equals(type, that.type);
	}

	@Override
	public int hashCode() {
		int result = id != null ? id.hashCode() : 0;
		result = 31 * result + (name != null ? name.hashCode() : 0);
		result = 31 * result + (type != null ? type.hashCode() : 0);
		return result;
	}

	@Override
	public String toString() {
		return "SimpleField{" +
			"id=" + id +
			", name='" + name + '\'' +
			", type=" + type +
			'}';
	}
}
