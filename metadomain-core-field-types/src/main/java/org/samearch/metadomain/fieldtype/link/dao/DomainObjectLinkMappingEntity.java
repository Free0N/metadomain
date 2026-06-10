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
@Table(name = "OBJECT_LINK_FIELD_CONFIG_MAPPING")
@Getter
@Setter
public class DomainObjectLinkMappingEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID", nullable = false)
	private Long id;

	@Column(name = "CONFIG_ID", nullable = false)
	private Long configId;

	@Column(name = "FIELD_ID", nullable = false)
	private Long fieldId;

}
