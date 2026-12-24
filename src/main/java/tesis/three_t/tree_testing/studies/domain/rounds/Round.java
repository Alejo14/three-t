package tesis.three_t.tree_testing.studies.domain.rounds;

import tesis.three_t.tree_testing.core.Entity;

public class Round extends Entity<RoundId> {
  private final TestLink textLink;
  private boolean isCurrent;
  private boolean testEnabled;

  private Round(RoundId id, TestLink link, boolean current, boolean testEnabled) {
    super(id);
    this.textLink = link;
    this.isCurrent = current;
    this.testEnabled = testEnabled;
  }

  public static Round createRound() {
    RoundId id = RoundId.generate();
    return new Round(id, TestLink.from(id), false, false);
  }

  public boolean isCurrentRound() {
    return isCurrent;
  }

  public void start() {
    isCurrent = true;
  }

  public void close() {
    isCurrent = false;
  }

  public boolean isTestEnabled() {
    return testEnabled;
  }

  public void enableTest() {
    testEnabled = true;
  }

  public void disableTest() {
    testEnabled = false;
  }

  public String getLink() {
    return textLink.value();
  }
}
