package tesis.three_t.tree_testing.studies.domain;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record StudyName(String value) implements ValueObject {
  private static final int MAX_LENGTH = 250;

  public static StudyName from(String value) {
    if (value == null || value.isBlank()) {
      throw DomainException.invalidValue("El nombre del estudio no puede ser nulo o vacío");
    }
    value = value.trim();
    if (value.length() > MAX_LENGTH) {
      throw DomainException.invalidValue("El nombre del estudio es demasiado largo");
    }
    return new StudyName(value);
  }
}
