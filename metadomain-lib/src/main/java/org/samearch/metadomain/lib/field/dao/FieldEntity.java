package org.samearch.metadomain.lib.field.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "FIELD")
@Getter
@Setter
public class FieldEntity {

	@Id
	@Column(name = "ID", nullable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "FIELD_NAME", nullable = false, unique = true)
	private String name;

	@Column(name = "TYPE_CLASS_NAME")
	private String typeClassName;

}
