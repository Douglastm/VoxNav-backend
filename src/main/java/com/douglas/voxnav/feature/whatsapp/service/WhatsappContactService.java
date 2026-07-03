package com.douglas.voxnav.feature.whatsapp.service;

import com.douglas.voxnav.feature.history.enums.HistoryEventType;
import com.douglas.voxnav.feature.history.service.HistoryService;
import com.douglas.voxnav.feature.session.service.SessionService;
import com.douglas.voxnav.feature.whatsapp.dto.request.CreateWhatsappContactRequest;
import com.douglas.voxnav.feature.whatsapp.dto.response.WhatsappContactResponse;
import com.douglas.voxnav.feature.whatsapp.entity.WhatsappContact;
import com.douglas.voxnav.feature.whatsapp.exception.WhatsappContactNotFoundException;
import com.douglas.voxnav.feature.whatsapp.mapper.WhatsappContactMapper;
import com.douglas.voxnav.feature.whatsapp.repository.WhatsappContactRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WhatsappContactService {

    private final WhatsappContactRepository whatsappContactRepository;
    private final WhatsappContactMapper whatsappContactMapper;
    private final SessionService sessionService;
    private final HistoryService historyService;

    @Transactional
    public WhatsappContactResponse create(CreateWhatsappContactRequest request) {
        sessionService.findActiveById(request.sessionId());

        WhatsappContact contact = whatsappContactMapper.toEntity(request);
        WhatsappContact saved = whatsappContactRepository.save(contact);

        historyService.record(saved.getSessionId(), HistoryEventType.WHATSAPP_CONTACT_CREATED,
                "Added WhatsApp contact " + saved.getName());

        return whatsappContactMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<WhatsappContactResponse> getBySession(String sessionId) {
        return whatsappContactMapper.toResponseList(whatsappContactRepository.findBySessionIdOrderByNameAsc(sessionId));
    }

    @Transactional(readOnly = true)
    public WhatsappContactResponse get(String contactId) {
        return whatsappContactMapper.toResponse(findById(contactId));
    }

    @Transactional
    public void delete(String contactId) {
        WhatsappContact contact = findById(contactId);
        whatsappContactRepository.delete(contact);

        historyService.record(contact.getSessionId(), HistoryEventType.WHATSAPP_CONTACT_REMOVED,
                "Removed WhatsApp contact " + contact.getName());
    }

    private WhatsappContact findById(String contactId) {
        return whatsappContactRepository.findById(contactId)
                .orElseThrow(() -> new WhatsappContactNotFoundException(contactId));
    }
}
