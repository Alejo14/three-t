package tesis.three_t.tree_testing.studies.application.interfaces;

import java.util.Optional;

import tesis.three_t.tree_testing.studies.domain.Study;
import tesis.three_t.tree_testing.studies.domain.StudyId;

public interface IStudyRepository {
  void save(Study study);

  Optional<Study> findById(StudyId id);

  void delete(StudyId id);
}
