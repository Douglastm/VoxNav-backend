package com.douglas.voxnav.feature.overlay.entity;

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
@Table(name = "overlay_hint")
public class OverlayHint extends BaseEntity {

    @Column(name = "session_id", nullable = false, length = 36)
    private String sessionId;

    @Column(name = "label", nullable = false, length = 150)
    private String label;

    @Column(name = "instruction", nullable = false, length = 500)
    private String instruction;

    @Column(name = "target_description", length = 500)
    private String targetDescription;

    @Column(name = "x_position", nullable = false)
    private Double positionX;

    @Column(name = "y_position", nullable = false)
    private Double positionY;

    @Column(name = "width", nullable = false)
    private Double width;

    @Column(name = "height", nullable = false)
    private Double height;
}
