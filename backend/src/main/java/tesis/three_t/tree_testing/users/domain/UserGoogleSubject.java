package tesis.three_t.tree_testing.users.domain;

import java.nio.charset.StandardCharsets;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record UserGoogleSubject(String value) implements ValueObject {
  private static final int CHAR_LIMIT = 255;

  public static UserGoogleSubject from(String subject) {
    if (subject == null || subject.isBlank()) {
      throw DomainException.invalidValue(
          "El campo 'sub' de Google no puede ser nulo o vacío");
    }
    subject = subject.trim();
    if (subject.length() > CHAR_LIMIT) {
      throw DomainException.invalidValue(
          "El campo 'sub' de Google es demasiado largo");
    }
    if (!StandardCharsets.US_ASCII.newEncoder().canEncode(subject)) {
      throw DomainException.invalidValue(
          "El campo 'sub' de Google contiene caracteres no válidos");
    }
    return new UserGoogleSubject(subject);
  }
}
