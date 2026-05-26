package org.samearch.metadomain.lib.objecttype.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.samearch.metadomain.lib.field.dao.FieldEntity;

import java.util.List;

@Entity
@Table(name = "OBJECT_TYPE")
@Getter
@Setter
public class DomainObjectTypeEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID", nullable = false)
	private Long id;

	@Column(name = "TYPE_NAME", unique = true)
	private String typeName;

	@ManyToMany
	@JoinTable(
		name = "OBJECT_TYPE_FIELDS",
		joinColumns = @JoinColumn(name = "object_type_id"),
		inverseJoinColumns = @JoinColumn(name = "field_id")
	)
	private List<FieldEntity> fields;

}
