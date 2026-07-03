package com.douglas.voxnav.feature.vision.dto.response;

import lombok.Builder;

@Builder
public record ScreenshotAnalysisResponse(
        String analysis
) {
}
