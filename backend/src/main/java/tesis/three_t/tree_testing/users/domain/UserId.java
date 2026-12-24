package tesis.three_t.tree_testing.users.domain;

import java.util.UUID;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record UserId(UUID value) implements ValueObject {
  public static UserId generate() {
    return new UserId(UUID.randomUUID());
  }

  public static UserId from(String id) {
    if (id == null || id.isBlank()) {
      throw DomainException.invalidValue(
          "El identificador del usuario no puede ser nulo o vacío");
    }
    id = id.trim();
    try {
      UUID uuid = UUID.fromString(id);
      return new UserId(uuid);
    } catch (IllegalArgumentException e) {
      throw DomainException.invalidValue(
          "El identificador del usuario no es válido");
    }
  }

  public static UserId from(UUID id) {
    if (id == null) {
      throw DomainException.invalidValue(
          "El identificador del usuario no puede ser nulo");
    }
    return new UserId(id);
  }
}
