package org.samearch.metadomain.fieldtype.link.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DomainObjectLinkConfigRepository extends CrudRepository<DomainObjectLinkConfigEntity, Long> {
	Optional<DomainObjectLinkConfigEntity> findByConfigurationName(String configName);
}
