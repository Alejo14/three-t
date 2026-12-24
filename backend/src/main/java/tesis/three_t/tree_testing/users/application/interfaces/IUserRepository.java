package tesis.three_t.tree_testing.users.application.interfaces;

import java.util.Optional;

import tesis.three_t.tree_testing.users.domain.User;
import tesis.three_t.tree_testing.users.domain.UserId;
import tesis.three_t.tree_testing.users.domain.UserEmail;
import tesis.three_t.tree_testing.users.domain.UserGoogleSubject;

public interface IUserRepository {
  UserId logInOrRegister(User user);

  void save(User user);

  Optional<User> findById(UserId id);

  Optional<User> findByEmail(UserEmail email);

  Optional<User> findByGoogleSubject(UserGoogleSubject subject);

  void delete(UserId id);
}
