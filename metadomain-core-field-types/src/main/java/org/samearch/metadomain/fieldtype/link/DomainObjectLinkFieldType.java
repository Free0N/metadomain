package org.samearch.metadomain.fieldtype.link;

import org.samearch.metadomain.api.DomainObject;
import org.samearch.metadomain.api.Field;
import org.samearch.metadomain.api.exception.fieldtype.IncompatibleValueType;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfig;
import org.samearch.metadomain.api.fieldtype.FieldTypeConfigManager;
import org.samearch.metadomain.fieldtype.AbstractIdentifiedFieldType;
import org.springframework.stereotype.Component;

@Component
public class DomainObjectLinkFieldType extends AbstractIdentifiedFieldType {

	@Override
	public String name() {
		return "Linked object field";
	}

	@Override
	public void setValue(DomainObject domainObject, Field field, FieldTypeConfig typeConfig, Object value) throws IncompatibleValueType {

	}

	@Override
	public Object getValue(DomainObject domainObject, Field field) {
		return null;
	}

	@Override
	public FieldTypeConfigManager configManager() {
		return null;
	}
}
