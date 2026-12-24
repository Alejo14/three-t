package tesis.three_t.tree_testing.studies.domain.rounds.trees;

import java.util.UUID;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record TreeId(UUID value) implements ValueObject {
  public static TreeId from(UUID value) {
    if (value == null) {
      throw DomainException.invalidValue("El identificador del árbol no puede ser nulo");
    }
    return new TreeId(value);
  }

  public static TreeId generate() {
    return new TreeId(UUID.randomUUID());
  }
}
