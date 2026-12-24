package tesis.three_t.tree_testing.users.data;

import tesis.three_t.tree_testing.users.data.entities.UserEntity;
import tesis.three_t.tree_testing.users.domain.User;

public class UserMapper {
  public static User fromEntity(UserEntity userEntity) {
    return User.rehydrate(
        userEntity.getId(),
        userEntity.getEmail(),
        userEntity.getFirstName(),
        userEntity.getLastName(),
        userEntity.isActive(),
        userEntity.getRole(),
        userEntity.getGoogleSubject());
  }
}
