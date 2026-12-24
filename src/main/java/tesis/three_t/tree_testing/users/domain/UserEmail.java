package tesis.three_t.tree_testing.users.domain;

import java.util.regex.Pattern;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record UserEmail(String value) implements ValueObject {
  private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@]+@[^@]+\\.[^@]+$");

  public static UserEmail from(String email) {
    if (email == null || email.isBlank()) {
      throw DomainException.invalidValue("El correo del usuario no puede ser nulo o vacío");
    }
    email = email.trim();
    if (!EMAIL_PATTERN.matcher(email).matches()) {
      throw DomainException.invalidValue("El correo del usuario no es válido");
    }
    return new UserEmail(email);
  }
}
