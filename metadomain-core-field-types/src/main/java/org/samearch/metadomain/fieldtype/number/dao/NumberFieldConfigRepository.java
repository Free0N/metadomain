package org.samearch.metadomain.fieldtype.number.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NumberFieldConfigRepository extends CrudRepository<NumberFieldConfigEntity, Long> {
	Optional<NumberFieldConfigEntity> findByConfigurationName(String configName);
}
