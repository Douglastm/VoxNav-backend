package com.douglas.voxnav.feature.overlay.repository;

import com.douglas.voxnav.feature.overlay.entity.OverlayHint;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OverlayHintRepository extends JpaRepository<OverlayHint, String> {

    List<OverlayHint> findBySessionIdOrderByCreatedAtAsc(String sessionId);
}
