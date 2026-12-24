package tesis.three_t.tree_testing.users.domain;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record UserName(String firstName, String lastName) implements ValueObject {
  private static final int MAX_LENGTH = 100;

  public String format() {
    if (lastName != null && !lastName.isBlank()) {
      return firstName + " " + lastName;
    }
    return firstName;
  }

  public static UserName from(String firstName, String lastName) {
    if (firstName == null || firstName.isBlank()) {
      throw DomainException.invalidValue(
          "El nombre del usuario no puede ser nulo o vacío");
    }
    firstName = firstName.trim();
    if (firstName.length() > MAX_LENGTH) {
      throw DomainException.invalidValue(
          "El nombre del usuario es demasiado largo");
    }
    lastName = lastName != null ? lastName.trim() : null;
    if (lastName != null && lastName.length() > MAX_LENGTH) {
      throw DomainException.invalidValue(
          "El apellido del usuario es demasiado largo");
    }
    return new UserName(firstName, lastName);
  }
}
