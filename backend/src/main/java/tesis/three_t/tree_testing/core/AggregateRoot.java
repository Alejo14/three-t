package tesis.three_t.tree_testing.core;

import java.util.ArrayList;
import java.util.List;

public abstract class AggregateRoot<T> extends Entity<T> {
  private final List<DomainEvent> domainEvents = new ArrayList<>();

  protected AggregateRoot(T id) {
    super(id);
  }

  protected void addDomainEvent(DomainEvent event) {
    domainEvents.add(event);
  }

  public List<DomainEvent> pullDomainEvents() {
    List<DomainEvent> events = new ArrayList<>(domainEvents);
    clearDomainEvents();
    return events;
  }

  public void clearDomainEvents() {
    domainEvents.clear();
  }
}
