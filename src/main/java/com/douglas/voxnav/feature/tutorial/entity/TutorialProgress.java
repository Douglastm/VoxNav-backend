package com.douglas.voxnav.feature.tutorial.entity;

import com.douglas.voxnav.feature.tutorial.enums.TutorialProgressStatus;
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
@Table(name = "tutorial_progress")
public class TutorialProgress extends BaseEntity {

    @Column(name = "session_id", nullable = false, length = 36)
    private String sessionId;

    @Column(name = "tutorial_id", nullable = false, length = 36)
    private String tutorialId;

    @Column(name = "current_step_order", nullable = false)
    private Integer currentStepOrder;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TutorialProgressStatus status;

    @Column(name = "started_at", nullable = false)
    private OffsetDateTime startedAt;

    @Column(name = "finished_at")
    private OffsetDateTime finishedAt;
}
