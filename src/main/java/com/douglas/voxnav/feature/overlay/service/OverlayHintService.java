package com.douglas.voxnav.feature.overlay.service;

import com.douglas.voxnav.feature.overlay.dto.request.CreateOverlayHintRequest;
import com.douglas.voxnav.feature.overlay.dto.response.OverlayHintResponse;
import com.douglas.voxnav.feature.overlay.entity.OverlayHint;
import com.douglas.voxnav.feature.overlay.exception.OverlayHintNotFoundException;
import com.douglas.voxnav.feature.overlay.mapper.OverlayHintMapper;
import com.douglas.voxnav.feature.overlay.repository.OverlayHintRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OverlayHintService {

    private final OverlayHintRepository overlayHintRepository;
    private final OverlayHintMapper overlayHintMapper;

    @Transactional
    public OverlayHintResponse create(CreateOverlayHintRequest request) {
        OverlayHint hint = overlayHintMapper.toEntity(request);
        OverlayHint saved = overlayHintRepository.save(hint);
        return overlayHintMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<OverlayHintResponse> getBySession(String sessionId) {
        return overlayHintMapper.toResponseList(overlayHintRepository.findBySessionIdOrderByCreatedAtAsc(sessionId));
    }

    @Transactional(readOnly = true)
    public OverlayHintResponse get(String overlayHintId) {
        return overlayHintMapper.toResponse(findById(overlayHintId));
    }

    @Transactional
    public void delete(String overlayHintId) {
        overlayHintRepository.delete(findById(overlayHintId));
    }

    private OverlayHint findById(String overlayHintId) {
        return overlayHintRepository.findById(overlayHintId)
                .orElseThrow(() -> new OverlayHintNotFoundException(overlayHintId));
    }
}
