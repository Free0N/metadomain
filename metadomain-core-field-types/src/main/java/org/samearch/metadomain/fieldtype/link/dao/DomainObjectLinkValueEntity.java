package org.samearch.metadomain.fieldtype.link.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "OBJECT_LINK_FIELD_VALUE")
@Getter
@Setter
public class DomainObjectLinkValueEntity {

	@Id
	@Column(name = "ID", nullable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "FIELD_ID", nullable = false)
	private Long fieldId;

	@Column(name = "OBJECT_ID", nullable = false)
	private Long objectId;

	/**
	 * Идентификатор слинкованного объекта
	 */
	@Column(name = "FIELD_VALUE")
	private Long value;

}
