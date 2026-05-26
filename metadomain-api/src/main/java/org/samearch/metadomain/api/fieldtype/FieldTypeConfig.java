package org.samearch.metadomain.api.fieldtype;

import org.samearch.metadomain.api.IdentitifedObject;
import org.samearch.metadomain.api.fieldtype.FieldType;

import java.util.Map;

public interface FieldTypeConfig extends IdentitifedObject {
	String name();
	Map<String, Object> config();
}
