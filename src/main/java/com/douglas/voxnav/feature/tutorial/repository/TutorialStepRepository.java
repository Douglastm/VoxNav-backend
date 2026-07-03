package com.douglas.voxnav.feature.tutorial.repository;

import com.douglas.voxnav.feature.tutorial.entity.TutorialStep;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TutorialStepRepository extends JpaRepository<TutorialStep, String> {

    Optional<TutorialStep> findByTutorialIdAndStepOrder(String tutorialId, Integer stepOrder);

    List<TutorialStep> findByTutorialIdOrderByStepOrderAsc(String tutorialId);

    long countByTutorialId(String tutorialId);
}
