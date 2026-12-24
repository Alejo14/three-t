package tesis.three_t.tree_testing.users.domain;

import java.util.Arrays;

import tesis.three_t.tree_testing.core.DomainException;

public enum UserRole {
  UNSET("Unset"),
  DESIGNER("Designer"),
  ADMIN("Administrator");

  private final String description;

  private UserRole(String description) {
    this.description = description;
  }

  public String getDescription() {
    return description;
  }

  public static UserRole from(String roleName) {
    if (roleName == null || roleName.isBlank()) {
      throw DomainException.invalidValue(
          "El rol del usuario no puede ser nulo o vacío");
    }
    String trimmedRoleName = roleName.trim();
    UserRole role = Arrays.stream(UserRole.values())
        .filter(userRole -> userRole.name().equalsIgnoreCase(trimmedRoleName))
        .findFirst()
        .orElseThrow(() -> DomainException.invalidValue(
            "El rol del usuario no es válido"));
    if (role == UNSET) {
      throw DomainException.invalidValue(
          "El rol del usuario no puede ser 'UNSET'");
    }
    return role;
  }

  public static UserRole rehydrate(String roleName) {
    return Arrays.stream(UserRole.values())
        .filter(userRole -> userRole.name().equalsIgnoreCase(roleName))
        .findFirst()
        .orElse(UserRole.UNSET);
  }
}
