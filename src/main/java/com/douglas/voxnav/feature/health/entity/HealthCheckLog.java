package com.douglas.voxnav.feature.health.entity;

import com.douglas.voxnav.feature.health.enums.HealthStatus;
import com.douglas.voxnav.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "health_check_log")
public class HealthCheckLog extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private HealthStatus status;

    @Column(name = "details", length = 500)
    private String details;

    @Column(name = "checked_at", nullable = false)
    private OffsetDateTime checkedAt;
}
