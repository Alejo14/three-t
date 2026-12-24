package tesis.three_t.tree_testing.studies.domain.rounds.trees;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record TreeNodeId(Long value) implements ValueObject {
  public static TreeNodeId from(Long value) {
    if (value == null) {
      throw DomainException.invalidValue("TreeNodeId value cannot be null");
    }
    return new TreeNodeId(value);
  }
}
