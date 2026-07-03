package com.douglas.voxnav.feature.tutorial.repository;

import com.douglas.voxnav.feature.tutorial.entity.Tutorial;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TutorialRepository extends JpaRepository<Tutorial, String> {

    Optional<Tutorial> findByCode(String code);
}
