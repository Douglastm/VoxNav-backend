package com.douglas.voxnav.feature.history.repository;

import com.douglas.voxnav.feature.history.entity.HistoryEntry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryEntryRepository extends JpaRepository<HistoryEntry, String> {

    List<HistoryEntry> findBySessionIdOrderByOccurredAtDesc(String sessionId);
}
