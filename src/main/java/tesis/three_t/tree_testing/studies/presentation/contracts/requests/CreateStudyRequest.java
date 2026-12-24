package tesis.three_t.tree_testing.studies.presentation.contracts.requests;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateStudyRequest {
  private final String name;
  private final String justification;
  private final String scope;
  private final Integer timeDuration;
  private final String costCurrency;
  private final String costAmount;
}
