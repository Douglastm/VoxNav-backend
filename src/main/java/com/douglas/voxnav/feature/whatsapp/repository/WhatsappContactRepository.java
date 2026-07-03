package com.douglas.voxnav.feature.whatsapp.repository;

import com.douglas.voxnav.feature.whatsapp.entity.WhatsappContact;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WhatsappContactRepository extends JpaRepository<WhatsappContact, String> {

    List<WhatsappContact> findBySessionIdOrderByNameAsc(String sessionId);
}
