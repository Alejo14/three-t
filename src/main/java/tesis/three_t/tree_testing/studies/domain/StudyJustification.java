package tesis.three_t.tree_testing.studies.domain;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record StudyJustification(String value) implements ValueObject {
  private static final int MAX_LENGTH = 5000;

  public static StudyJustification from(String value) {
    if (value != null) {
      value = value.trim();
      if (value.length() > MAX_LENGTH) {
        throw DomainException.invalidValue("La justificación del estudio es demasiado larga");
      }
    }
    return new StudyJustification(value);
  }
}
