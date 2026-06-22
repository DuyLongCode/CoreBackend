package com.corebackend.DataResource;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "com.corebackend.DataLayer")
@EnableJpaRepositories(basePackages = "com.corebackend.DataLayer")
public class PostgresConfig {
}
