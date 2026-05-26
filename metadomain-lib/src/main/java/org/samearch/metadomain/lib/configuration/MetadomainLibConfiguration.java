package org.samearch.metadomain.lib.configuration;

import org.samearch.metadomain.api.DbChangelogProvider;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@ComponentScan(basePackages = "org.samearch.metadomain.lib.**")
@EnableJpaRepositories(basePackages = "org.samearch.metadomain.lib.**")
@EntityScan(basePackages = "org.samearch.metadomain.lib.**")
@EnableAsync
public class MetadomainLibConfiguration {
	@Bean
	public DbChangelogProvider metadomainLibMasterLiquibaseConfiguration() {
		return new DbChangelogProvider() {
			@Override
			public String changelogMasterPath() {
				return "classpath:db/changelog/master.changelog.yaml";
			}
			@Override
			public int order() {
				return 0;
			}
		};
	}
}
