package tesis.three_t.tree_testing.studies.application.commands.create_study;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateStudyCommand {
  private final String name;
  private final String justification;
  private final String scope;
  private final Integer timeDuration;
  private final String costCurrency;
  private final String costAmount;
}
