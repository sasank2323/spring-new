//package com.example.demo;
//
//import org.springframework.boot.test.context.TestConfiguration;
//import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
//import org.springframework.context.annotation.Bean;
//import org.testcontainers.containers.MySQLContainer;
//import org.testcontainers.utility.DockerImageName;
//
//@TestConfiguration
//public class TestContainerConfiguration {

////    @Bean
////    @ServiceConnection
////    MySQLContainer<?> mysqlContainer() {
////
////        return new MySQLContainer<>(
////                DockerImageName.parse("mysql:8.0")
////        )
////                .withDatabaseName("testdb")
////                .withUsername("test")
////                .withPassword("test");
////    }
//}


package com.example.demo;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration(proxyBeanMethods = false)
public class TestContainerConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer(
                DockerImageName.parse("pgvector/pgvector:pg16")
                        .asCompatibleSubstituteFor("postgres")
        );
    }
}
