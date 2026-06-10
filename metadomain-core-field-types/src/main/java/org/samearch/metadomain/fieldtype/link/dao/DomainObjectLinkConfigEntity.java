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
@Table(name = "OBJECT_LINK_FIELD_CONFIG")
@Getter
@Setter
public class DomainObjectLinkConfigEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID", nullable = false)
	private Long id;

	@Column(name = "CONFIGURATION_NAME", nullable = false)
	private String configurationName;

}
