package tesis.three_t.tree_testing.core;

import java.time.LocalDateTime;

public abstract class DomainEvent {
  private final LocalDateTime eventDateTime;

  protected DomainEvent() {
    eventDateTime = LocalDateTime.now();
  }

  public LocalDateTime getEventDateTime() {
    return eventDateTime;
  }
}
