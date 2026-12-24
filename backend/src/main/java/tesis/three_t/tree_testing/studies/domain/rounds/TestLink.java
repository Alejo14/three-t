package tesis.three_t.tree_testing.studies.domain.rounds;

import java.util.regex.Pattern;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record TestLink(String value) implements ValueObject {
  private static final String BASE_URL = "https://localhost:3000";
  private static final Pattern LINK_PATTERN = Pattern.compile(
      "^" + Pattern.quote(BASE_URL) + "/[0-9a-fA-F-]{36}$");

  public static TestLink from(RoundId roundId) {
    String link = BASE_URL + '/' + roundId.value();
    if (link == null || link.isBlank()) {
      throw DomainException.invalidValue("El enlace de la ronda no puede ser nulo o vacío");
    }
    link = link.trim();
    if (!LINK_PATTERN.matcher(link).matches()) {
      throw DomainException.invalidValue("El enlace de la ronda no es válido");
    }
    return new TestLink(link);
  }
}
