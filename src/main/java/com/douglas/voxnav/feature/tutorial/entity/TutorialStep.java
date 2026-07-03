package com.douglas.voxnav.feature.tutorial.entity;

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
@Table(name = "tutorial_step")
public class TutorialStep extends BaseEntity {

    @Column(name = "tutorial_id", nullable = false, length = 36)
    private String tutorialId;

    @Column(name = "step_order", nullable = false)
    private Integer stepOrder;

    @Column(name = "instruction", nullable = false, length = 500)
    private String instruction;
}
