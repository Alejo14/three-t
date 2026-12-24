package tesis.three_t.tree_testing.studies.presentation.contracts.responses;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateStudyResponse {
  public final UUID id;
}
