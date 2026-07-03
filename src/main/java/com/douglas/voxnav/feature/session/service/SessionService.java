package com.douglas.voxnav.feature.session.service;

import com.douglas.voxnav.feature.session.dto.request.StartSessionRequest;
import com.douglas.voxnav.feature.session.dto.response.SessionResponse;
import com.douglas.voxnav.feature.session.entity.Session;
import com.douglas.voxnav.feature.session.enums.SessionStatus;
import com.douglas.voxnav.feature.session.exception.SessionNotActiveException;
import com.douglas.voxnav.feature.session.exception.SessionNotFoundException;
import com.douglas.voxnav.feature.session.mapper.SessionMapper;
import com.douglas.voxnav.feature.session.repository.SessionRepository;
import com.douglas.voxnav.feature.history.enums.HistoryEventType;
import com.douglas.voxnav.feature.history.service.HistoryService;
import java.time.Clock;
import java.time.OffsetDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final SessionMapper sessionMapper;
    private final HistoryService historyService;
    private final Clock clock;

    @Transactional
    public SessionResponse start(StartSessionRequest request) {
        Session session = sessionMapper.toEntity(request);
        session.setStatus(SessionStatus.ACTIVE);
        session.setStartedAt(OffsetDateTime.now(clock));

        Session saved = sessionRepository.save(session);
        historyService.record(saved.getId(), HistoryEventType.SESSION_STARTED, "Session started for device " + saved.getDeviceId());

        return sessionMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public SessionResponse get(String sessionId) {
        return sessionMapper.toResponse(findById(sessionId));
    }

    @Transactional
    public SessionResponse finish(String sessionId) {
        Session session = findById(sessionId);

        if (session.getStatus() == SessionStatus.FINISHED) {
            return sessionMapper.toResponse(session);
        }

        session.setStatus(SessionStatus.FINISHED);
        session.setFinishedAt(OffsetDateTime.now(clock));

        Session saved = sessionRepository.save(session);
        historyService.record(saved.getId(), HistoryEventType.SESSION_FINISHED, "Session finished");

        return sessionMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Session findById(String sessionId) {
        return sessionRepository.findById(sessionId)
                .orElseThrow(() -> new SessionNotFoundException(sessionId));
    }

    @Transactional(readOnly = true)
    public Session findActiveById(String sessionId) {
        Session session = findById(sessionId);
        if (session.getStatus() != SessionStatus.ACTIVE) {
            throw new SessionNotActiveException(sessionId);
        }
        return session;
    }
}
