package tesis.three_t.tree_testing.studies.application.commands.create_study;

import java.util.UUID;

import org.springframework.stereotype.Service;

import tesis.three_t.tree_testing.studies.application.interfaces.IStudyRepository;
import tesis.three_t.tree_testing.studies.domain.Study;

@Service
public final class CreateStudyCommandHandler {
  private final IStudyRepository studyRepository;

  public CreateStudyCommandHandler(IStudyRepository studyRepository) {
    this.studyRepository = studyRepository;
  }

  public UUID handle(CreateStudyCommand command) {
    Study study = Study.create(
        command.getName(),
        command.getJustification(),
        command.getScope(),
        command.getTimeDuration(),
        command.getCostCurrency(),
        command.getCostAmount());

    studyRepository.save(study);

    return study.getId().value();
  }
}
