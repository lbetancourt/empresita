package co.accesspark.empresita.application;

import co.accesspark.empresita.domain.model.User;

public interface UserUseCase {
    User save(User user);
}
