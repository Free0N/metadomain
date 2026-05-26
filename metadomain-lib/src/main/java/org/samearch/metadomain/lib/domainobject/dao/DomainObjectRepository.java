package org.samearch.metadomain.lib.domainobject.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DomainObjectRepository extends CrudRepository<DomainObjectEntity, Long> {
}
