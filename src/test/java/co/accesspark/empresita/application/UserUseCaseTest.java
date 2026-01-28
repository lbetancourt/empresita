package co.accesspark.empresita.application;

import co.accesspark.empresita.domain.model.User;
import co.accesspark.empresita.domain.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
public class UserUseCaseTest {

    private UserUseCase userUseCase;

    @MockitoBean
    private UserRepositoryPort userRepositoryPort;

    @BeforeEach
    void setUp() {
        userUseCase = new UserService(userRepositoryPort);
    }

    @Test
    public void givenUserWhenSaveThenReturnUser() {
        User user = new User();
        user.setName("Luis");
        user.setAge(37);
        user.setCity("Bogota");

        Mockito.when(userRepositoryPort.save(Mockito.any())).thenReturn(user);

        var userSaved = userUseCase.save(user);

        Assertions.assertEquals(userSaved.getName(), user.getName());
        Assertions.assertEquals(userSaved.getAge(), user.getAge());
        Assertions.assertEquals(userSaved.getCity(), user.getCity());
    }
}
