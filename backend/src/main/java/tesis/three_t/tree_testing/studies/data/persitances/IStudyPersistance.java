package tesis.three_t.tree_testing.studies.data.persitances;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import tesis.three_t.tree_testing.studies.data.entities.StudyEntity;

public interface IStudyPersistance extends JpaRepository<StudyEntity, UUID> {

}
