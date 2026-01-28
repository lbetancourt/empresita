package co.accesspark.empresita.domain.service;

import co.accesspark.empresita.application.UserRepositoryPort;
import co.accesspark.empresita.application.UserUseCase;
import co.accesspark.empresita.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public User save(User user) {
        return userRepositoryPort.save(user);
    }
}
