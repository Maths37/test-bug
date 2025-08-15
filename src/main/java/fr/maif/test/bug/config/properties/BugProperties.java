package fr.maif.test.bug.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author 97211P
 */
@ConfigurationProperties(prefix = "bug")
public record BugProperties(
        String main,
        String jdbcUrl,
        String username,
        String password
) {
}

