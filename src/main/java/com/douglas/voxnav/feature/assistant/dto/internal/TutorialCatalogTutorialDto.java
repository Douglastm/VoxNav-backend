package com.douglas.voxnav.feature.assistant.dto.internal;

import java.util.List;

public record TutorialCatalogTutorialDto(
        String code,
        String title,
        String description,
        List<TutorialCatalogStepDto> steps
) {
}
