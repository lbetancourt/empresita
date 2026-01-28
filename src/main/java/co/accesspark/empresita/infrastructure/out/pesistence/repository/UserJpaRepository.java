package co.accesspark.empresita.infrastructure.out.pesistence.repository;

import co.accesspark.empresita.infrastructure.out.pesistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, Integer> {
}
