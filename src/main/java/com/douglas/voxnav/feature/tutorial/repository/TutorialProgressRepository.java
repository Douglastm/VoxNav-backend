package com.douglas.voxnav.feature.tutorial.repository;

import com.douglas.voxnav.feature.tutorial.entity.TutorialProgress;
import com.douglas.voxnav.feature.tutorial.enums.TutorialProgressStatus;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TutorialProgressRepository extends JpaRepository<TutorialProgress, String> {

    boolean existsBySessionIdAndTutorialIdAndStatus(String sessionId, String tutorialId, TutorialProgressStatus status);

    Optional<TutorialProgress> findBySessionIdAndTutorialIdAndStatus(String sessionId, String tutorialId, TutorialProgressStatus status);
}
