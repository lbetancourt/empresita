package co.accesspark.empresita.application;

import co.accesspark.empresita.Application;
import co.accesspark.empresita.domain.model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(classes = Application.class, properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=true"
})
@Testcontainers
public class UserUseCaseIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withInitScript("schema.sql");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        // Inyectamos dinámicamente los valores del contenedor en las propiedades de Spring
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserUseCase userUseCase;

    @Test
    public void givenUserWhenSaveThenReturnUser() {
        User user = new User();
        user.setName("Luis");
        user.setAge(37);
        user.setCity("Bogota");

        var userSaved = userUseCase.save(user);

        Assertions.assertEquals(userSaved.getName(), user.getName());
        Assertions.assertEquals(userSaved.getAge(), user.getAge());
        Assertions.assertEquals(userSaved.getCity(), user.getCity());
    }
}
