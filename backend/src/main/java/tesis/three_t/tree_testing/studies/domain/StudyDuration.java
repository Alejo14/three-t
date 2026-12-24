package tesis.three_t.tree_testing.studies.domain;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record StudyDuration(Integer days) implements ValueObject {
  private final static int MIN_DURATION_DAYS = 1;
  private final static int MAX_DURATION_DAYS = 30;

  public static StudyDuration from(Integer days) {
    if (days == null) {
      throw DomainException.invalidValue("La duración del estudio no puede ser nula");
    }
    if (days < MIN_DURATION_DAYS) {
      throw DomainException.invalidValue("La duración del estudio es demasiado corta");
    }
    if (days > MAX_DURATION_DAYS) {
      throw DomainException.invalidValue("La duración del estudio es demasiado larga");
    }
    return new StudyDuration(days);
  }
}
