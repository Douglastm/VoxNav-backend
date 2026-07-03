package com.douglas.voxnav.feature.history.service;

import com.douglas.voxnav.feature.history.dto.response.HistoryEntryResponse;
import com.douglas.voxnav.feature.history.entity.HistoryEntry;
import com.douglas.voxnav.feature.history.enums.HistoryEventType;
import com.douglas.voxnav.feature.history.mapper.HistoryEntryMapper;
import com.douglas.voxnav.feature.history.repository.HistoryEntryRepository;
import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HistoryService {

    private final HistoryEntryRepository historyEntryRepository;
    private final HistoryEntryMapper historyEntryMapper;
    private final Clock clock;

    @Transactional
    public void record(String sessionId, HistoryEventType eventType, String description) {
        HistoryEntry entry = HistoryEntry.builder()
                .sessionId(sessionId)
                .eventType(eventType)
                .description(description)
                .occurredAt(OffsetDateTime.now(clock))
                .build();

        historyEntryRepository.save(entry);
    }

    @Transactional(readOnly = true)
    public List<HistoryEntryResponse> getBySession(String sessionId) {
        return historyEntryMapper.toResponseList(historyEntryRepository.findBySessionIdOrderByOccurredAtDesc(sessionId));
    }
}
