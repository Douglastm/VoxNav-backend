package com.douglas.voxnav.feature.whatsapp.controller;

import com.douglas.voxnav.feature.whatsapp.dto.request.CreateWhatsappContactRequest;
import com.douglas.voxnav.feature.whatsapp.dto.response.WhatsappContactResponse;
import com.douglas.voxnav.feature.whatsapp.service.WhatsappContactService;
import com.douglas.voxnav.shared.response.ApiResponse;
import com.douglas.voxnav.shared.validation.UuidValue;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "WhatsApp")
@Validated
@RestController
@RequestMapping("/whatsapp/contacts")
@RequiredArgsConstructor
public class WhatsappContactController {

    private final WhatsappContactService whatsappContactService;

    @Operation(summary = "Register a WhatsApp contact for a session")
    @PostMapping
    public ResponseEntity<ApiResponse<WhatsappContactResponse>> create(@Valid @RequestBody CreateWhatsappContactRequest request) {
        return ResponseEntity.ok(ApiResponse.of(whatsappContactService.create(request)));
    }

    @Operation(summary = "List WhatsApp contacts registered for a session")
    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<ApiResponse<List<WhatsappContactResponse>>> getBySession(@PathVariable @UuidValue String sessionId) {
        return ResponseEntity.ok(ApiResponse.of(whatsappContactService.getBySession(sessionId)));
    }

    @Operation(summary = "Get a WhatsApp contact by id")
    @GetMapping("/{contactId}")
    public ResponseEntity<ApiResponse<WhatsappContactResponse>> get(@PathVariable @UuidValue String contactId) {
        return ResponseEntity.ok(ApiResponse.of(whatsappContactService.get(contactId)));
    }

    @Operation(summary = "Remove a WhatsApp contact")
    @DeleteMapping("/{contactId}")
    public ResponseEntity<Void> delete(@PathVariable @UuidValue String contactId) {
        whatsappContactService.delete(contactId);
        return ResponseEntity.noContent().build();
    }
}
