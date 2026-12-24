package tesis.three_t.tree_testing.studies.domain.rounds;

import java.util.UUID;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record RoundId(UUID value) implements ValueObject {
  public static RoundId from(UUID value) {
    if (value == null) {
      throw DomainException.invalidValue("El identificador de la ronda no puede ser nulo");
    }
    return new RoundId(value);
  }

  public static RoundId generate() {
    return new RoundId(UUID.randomUUID());
  }
}
