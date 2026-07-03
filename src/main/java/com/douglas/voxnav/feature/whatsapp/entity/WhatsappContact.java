package com.douglas.voxnav.feature.whatsapp.entity;

import com.douglas.voxnav.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "whatsapp_contact")
public class WhatsappContact extends BaseEntity {

    @Column(name = "session_id", nullable = false, length = 36)
    private String sessionId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;
}
