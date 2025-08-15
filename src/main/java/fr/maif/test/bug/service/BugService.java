package fr.maif.test.bug.service;

import com.zaxxer.hikari.HikariDataSource;
import fr.maif.test.bug.config.properties.BugProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author 97211P
 */
@Service
@RequiredArgsConstructor
public class BugService {
    private final HikariDataSource dataSource;
    private final BugProperties bugProperties;

    public void test() {
        System.out.println(bugProperties.jdbcUrl());
    }
}
