package org.samearch.metadomain.lib.field.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FieldRepository extends CrudRepository<FieldEntity, Long> {
	Optional<FieldEntity> findByName(String name);
}
