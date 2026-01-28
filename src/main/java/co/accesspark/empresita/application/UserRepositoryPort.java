package co.accesspark.empresita.application;

import co.accesspark.empresita.domain.model.User;

public interface UserRepositoryPort {
    User save(User user);
}
