package tesis.three_t.tree_testing.studies.presentation.controllers;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tesis.three_t.tree_testing.studies.application.commands.create_study.CreateStudyCommand;
import tesis.three_t.tree_testing.studies.application.commands.create_study.CreateStudyCommandHandler;
import tesis.three_t.tree_testing.studies.presentation.contracts.requests.CreateStudyRequest;
import tesis.three_t.tree_testing.studies.presentation.contracts.responses.CreateStudyResponse;

@RestController
@RequestMapping("/v1/studies")
public class StudyController {
  private final CreateStudyCommandHandler createStudyCommandHandler;

  public StudyController(CreateStudyCommandHandler handler) {
    this.createStudyCommandHandler = handler;
  }

  @PostMapping
  public ResponseEntity<CreateStudyResponse> createStudy(
      @RequestBody CreateStudyRequest request) {
    CreateStudyCommand command = new CreateStudyCommand(
        request.getName(),
        request.getJustification(),
        request.getScope(),
        request.getTimeDuration(),
        request.getCostCurrency(),
        request.getCostAmount());
    CreateStudyResponse response = new CreateStudyResponse(
        createStudyCommandHandler.handle(command));

    URI location = URI.create("/studies/" + response.getId());
    return ResponseEntity.created(location).body(response);
  }
}
