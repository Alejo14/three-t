package tesis.three_t.tree_testing.studies.domain;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record StudyScope(String value) implements ValueObject {
  private static final int MAX_LENGTH = 2500;

  public static StudyScope from(String value) {
    if (value != null) {
      value = value.trim();
      if (value.length() > MAX_LENGTH) {
        throw DomainException.invalidValue("El alcance del estudio es demasiado largo");
      }
    }
    return new StudyScope(value);
  }
}
