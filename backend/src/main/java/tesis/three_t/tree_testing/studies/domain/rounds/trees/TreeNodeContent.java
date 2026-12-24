package tesis.three_t.tree_testing.studies.domain.rounds.trees;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record TreeNodeContent(String content) implements ValueObject {
  private static final int MAX_LENGTH = 100;

  public static TreeNodeContent from(String value) {
    if (value == null || value.isEmpty()) {
      throw DomainException.invalidValue("TreeNodeContent value cannot be null or empty");
    }
    if (value.length() > MAX_LENGTH) {
      throw DomainException.invalidValue(
          "TreeNodeContent value cannot exceed " + MAX_LENGTH + " characters");
    }
    return new TreeNodeContent(value);
  }
}
