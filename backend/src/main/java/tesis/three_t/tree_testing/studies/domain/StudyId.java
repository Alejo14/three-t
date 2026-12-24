package tesis.three_t.tree_testing.studies.domain;

import java.util.UUID;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record StudyId(UUID value) implements ValueObject {
  public static StudyId from(UUID value) {
    if (value == null) {
      throw DomainException.invalidValue("El identificador del estudio no puede ser nulo");
    }
    return new StudyId(value);
  }

  public static StudyId generate() {
    return new StudyId(UUID.randomUUID());
  }
}
