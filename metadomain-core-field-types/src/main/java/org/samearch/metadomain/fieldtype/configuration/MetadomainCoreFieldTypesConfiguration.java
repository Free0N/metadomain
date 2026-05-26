package org.samearch.metadomain.fieldtype.configuration;

import org.samearch.metadomain.api.DbChangelogProvider;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@ComponentScan(basePackages = "org.samearch.metadomain.fieldtype.**")
@EnableJpaRepositories(basePackages = "org.samearch.metadomain.fieldtype.**")
@EntityScan(basePackages = "org.samearch.metadomain.fieldtype.**")
@EnableAsync
public class MetadomainCoreFieldTypesConfiguration {
	@Bean
	public DbChangelogProvider metadomainLibCoreFieldsLiquibaseConfiguration() {
		return () -> "classpath:db/changelog/core-fields.changelog.yaml";
	}
}
