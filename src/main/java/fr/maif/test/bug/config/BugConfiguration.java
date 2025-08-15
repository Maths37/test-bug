package fr.maif.test.bug.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import fr.maif.test.bug.config.properties.BugProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.jdbc.DatabaseDriver;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * Main datain Spring Boot configuration.
 *
 * @author F. LUTZ (97211P)
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(BugProperties.class)
public class BugConfiguration {
    @Bean
    public HikariDataSource dataSource(BugProperties bugProperties, ConfigurableApplicationContext context) {
        HikariConfig hikariConfig = new HikariConfig();

        System.out.println("Active profile : " + System.getenv("SPRING_PROFILES_ACTIVE"));
        System.out.println("Profiles : " + Arrays.asList(context.getEnvironment().getDefaultProfiles()));
        System.out.println("Main yaml : " + bugProperties.main());
        System.out.println("Profile yaml : " + bugProperties.jdbcUrl());
        System.exit(3);
        String jdbcUrl = bugProperties.jdbcUrl();
        hikariConfig.setDriverClassName(DatabaseDriver.fromJdbcUrl(jdbcUrl).getDriverClassName());
        hikariConfig.setJdbcUrl(jdbcUrl);
        hikariConfig.setUsername(bugProperties.username());
        hikariConfig.setPassword(bugProperties.password());

        return new HikariDataSource(hikariConfig);
    }
}
