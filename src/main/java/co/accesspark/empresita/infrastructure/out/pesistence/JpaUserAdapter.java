package co.accesspark.empresita.infrastructure.out.pesistence;

import co.accesspark.empresita.application.UserRepositoryPort;
import co.accesspark.empresita.domain.model.User;
import co.accesspark.empresita.infrastructure.out.pesistence.entity.UserEntity;
import co.accesspark.empresita.infrastructure.out.pesistence.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JpaUserAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    @Override
    public User save(User user) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(user.getName());
        userEntity.setCity(user.getCity());
        userEntity.setAge(user.getAge());
        var userEntitySaved = userJpaRepository.save(userEntity);
        return toUser(userEntitySaved);
    }

    private User toUser(UserEntity userEntity) {
        User user = new User();
        user.setId(userEntity.getId());
        user.setName(userEntity.getName());
        user.setCity(userEntity.getCity());
        user.setAge(userEntity.getAge());
        return user;
    }
}
