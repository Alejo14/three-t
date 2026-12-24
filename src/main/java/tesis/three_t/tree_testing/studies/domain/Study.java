package tesis.three_t.tree_testing.studies.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import tesis.three_t.tree_testing.core.AggregateRoot;
import tesis.three_t.tree_testing.studies.domain.rounds.Round;

public class Study extends AggregateRoot<StudyId> {
  private StudyName name;
  private StudyJustification justification;
  private StudyScope scope;
  private StudyDuration duration;
  private StudyCost cost;
  private final List<Round> rounds;

  public Study(
      StudyId id,
      StudyName name,
      StudyJustification justification,
      StudyScope scope,
      StudyDuration duration,
      StudyCost cost) {
    super(id);
    this.name = name;
    this.justification = justification;
    this.scope = scope;
    this.cost = cost;
    this.duration = duration;
    this.rounds = new ArrayList<>();
  }

  public static Study create(
      String name,
      String justification,
      String scope,
      Integer duration,
      String costCurrency,
      String costAmount) {
    return new Study(
        StudyId.generate(),
        StudyName.from(name),
        StudyJustification.from(justification),
        StudyScope.from(scope),
        StudyDuration.from(duration),
        StudyCost.from(StudyCostCurrency.from(costCurrency), new BigDecimal(costAmount)));
  }

  public StudyName getName() {
    return name;
  }

  public StudyJustification getJustification() {
    return justification;
  }

  public StudyScope getScope() {
    return scope;
  }

  public StudyDuration getTimeDuration() {
    return duration;
  }

  public StudyCost getCost() {
    return cost;
  }

  public void renameStudy(String name) {
    this.name = StudyName.from(name);
  }

  public void updateJustification(String justification) {
    this.justification = StudyJustification.from(justification);
  }

  public void updateScope(String scope) {
    this.scope = StudyScope.from(scope);
  }

  public void updateCost(String currency, String amount) {
    this.cost = StudyCost.from(StudyCostCurrency.from(currency), new BigDecimal(amount));
  }

  public void updateTimeDuration(Integer duration) {
    this.duration = StudyDuration.from(duration);
  }

  public void AddRound() {
    Round round = Round.createRound();
    rounds.add(round);
  }
}
