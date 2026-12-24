package tesis.three_t.tree_testing.core;

import java.util.Objects;

public abstract class Entity<T> {
  protected T id;

  protected Entity(T id) {
    this.id = id;
  }

  public T getId() {
    return id;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null || getClass() != object.getClass()) {
      return false;
    }
    Entity<?> entity = (Entity<?>) object;
    return Objects.equals(id, entity.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }
}
