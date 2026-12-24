package tesis.three_t.tree_testing.users.data.persitances;

import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tesis.three_t.tree_testing.users.data.entities.UserEntity;

public interface IUserPersistance extends JpaRepository<UserEntity, UUID> {
  Optional<UserEntity> findByGoogleSubject(String subject);
  Optional<UserEntity> findByEmail(String email);
}
