package tesis.three_t.tree_testing.users.data;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import tesis.three_t.tree_testing.users.application.interfaces.IUserRepository;
import tesis.three_t.tree_testing.users.data.entities.UserEntity;
import tesis.three_t.tree_testing.users.data.persitances.IUserPersistance;
import tesis.three_t.tree_testing.users.domain.User;
import tesis.three_t.tree_testing.users.domain.UserEmail;
import tesis.three_t.tree_testing.users.domain.UserGoogleSubject;
import tesis.three_t.tree_testing.users.domain.UserId;

@Repository
public class UserRepository implements IUserRepository {
  private final IUserPersistance persistance;

  public UserRepository(IUserPersistance persistance) {
    this.persistance = persistance;
  }

  @Override
  public UserId logInOrRegister(User user) {
    UserEntity userEntity = persistance
        .findByGoogleSubject(user.getGoogleSubject().value())
        .orElse(new UserEntity());

    if (userEntity.getId() == null) {
      userEntity.setId(user.getId().value());
      userEntity.setFirstName(user.getName().firstName());
      userEntity.setLastName(user.getName().lastName());
      userEntity.setActive(user.isActive());
      userEntity.setRole(user.getRole().getDescription());
      userEntity.setGoogleSubject(user.getGoogleSubject().value());
      userEntity.setEmail(user.getEmail().value());
      userEntity.setCreatedBy(user.getId().value());
      userEntity.setCreatedOn(LocalDateTime.now());
      userEntity.setUpdatedBy(user.getId().value());
      userEntity.setUpdatedOn(LocalDateTime.now());
    }

    userEntity.setLastLogin(LocalDateTime.now());

    persistance.save(userEntity);
    persistance.flush();

    return UserId.from(userEntity.getId());
  }

  @Override
  public void save(User user) {
    UserEntity userEntity = persistance
        .findById(user.getId().value())
        .orElse(new UserEntity());

    if (userEntity.getId() == null) {
      userEntity.setId(user.getId().value());
      userEntity.setCreatedBy(user.getId().value());
      userEntity.setCreatedOn(LocalDateTime.now());
    }
    userEntity.setFirstName(user.getName().firstName());
    userEntity.setLastName(user.getName().lastName());
    userEntity.setActive(user.isActive());
    userEntity.setRole(user.getRole().name());
    userEntity.setGoogleSubject(user.getGoogleSubject().value());
    userEntity.setEmail(user.getEmail().value());
    userEntity.setUpdatedBy(user.getId().value());
    userEntity.setUpdatedOn(LocalDateTime.now());

    persistance.save(userEntity);
    persistance.flush();
  }

  @Override
  public Optional<User> findById(UserId id) {
    UserEntity userEntity = persistance
        .findById(id.value())
        .orElse(null);

    if (userEntity == null) {
      return Optional.empty();
    }

    return Optional.of(UserMapper.fromEntity(userEntity));
  }

  @Override
  public Optional<User> findByGoogleSubject(UserGoogleSubject subject) {
    UserEntity userEntity = persistance
        .findByGoogleSubject(subject.value())
        .orElse(null);

    if (userEntity == null) {
      return Optional.empty();
    }

    return Optional.of(UserMapper.fromEntity(userEntity));
  }

  @Override
  public Optional<User> findByEmail(UserEmail email) {
    UserEntity userEntity = persistance
        .findByEmail(email.value()).orElse(null);

    if (userEntity == null) {
      return Optional.empty();
    }

    return Optional.of(UserMapper.fromEntity(userEntity));
  }

  @Override
  @Transactional
  public void delete(UserId id) {
    UserEntity userEntity = persistance
        .findById(id.value())
        .orElse(null);

    if (userEntity == null) {
      return;
    }

    persistance.delete(userEntity);
    persistance.flush();
  }
}
