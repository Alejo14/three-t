package tesis.three_t.tree_testing.studies.data;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import tesis.three_t.tree_testing.studies.application.interfaces.IStudyRepository;
import tesis.three_t.tree_testing.studies.data.entities.StudyEntity;
import tesis.three_t.tree_testing.studies.data.persitances.IStudyPersistance;
import tesis.three_t.tree_testing.studies.domain.Study;
import tesis.three_t.tree_testing.studies.domain.StudyId;

@Repository
public class StudyRepository implements IStudyRepository {
  private final IStudyPersistance persistance;

  public StudyRepository(IStudyPersistance persistance) {
    this.persistance = persistance;
  }

  @Override
  public void save(Study study) {
    StudyEntity studyEntity = new StudyEntity(
        study.getId().value(),
        study.getName().value(),
        study.getJustification().value(),
        study.getScope().value(),
        study.getTimeDuration().days(),
        study.getCost().currency().name(),
        study.getCost().amount());

    persistance.save(studyEntity);
    persistance.flush();
  }

  @Override
  public Optional<Study> findById(StudyId id) {
    throw new UnsupportedOperationException("Not supported yet.");
  }

  @Override
  @Transactional
  public void delete(StudyId id) {
    throw new UnsupportedOperationException("Not supported yet.");
  }
}
