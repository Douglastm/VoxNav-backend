package com.douglas.voxnav.feature.tutorial.mapper;

import com.douglas.voxnav.feature.tutorial.dto.response.TutorialProgressResponse;
import com.douglas.voxnav.feature.tutorial.dto.response.TutorialStepResponse;
import com.douglas.voxnav.feature.tutorial.entity.TutorialProgress;
import com.douglas.voxnav.feature.tutorial.entity.TutorialStep;
import com.douglas.voxnav.shared.config.MapStructCentralConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapStructCentralConfig.class)
public interface TutorialMapper {

    @Mapping(target = "stepOrder", source = "step.stepOrder")
    @Mapping(target = "instruction", source = "step.instruction")
    @Mapping(target = "totalSteps", source = "totalSteps")
    @Mapping(target = "lastStep", source = "lastStep")
    TutorialStepResponse toStepResponse(TutorialStep step, Integer totalSteps, boolean lastStep);

    @Mapping(target = "progressId", source = "progress.id")
    @Mapping(target = "status", source = "progress.status")
    @Mapping(target = "startedAt", source = "progress.startedAt")
    @Mapping(target = "finishedAt", source = "progress.finishedAt")
    @Mapping(target = "tutorialCode", source = "tutorialCode")
    @Mapping(target = "tutorialTitle", source = "tutorialTitle")
    @Mapping(target = "currentStep", source = "currentStep")
    TutorialProgressResponse toProgressResponse(TutorialProgress progress, String tutorialCode, String tutorialTitle,
                                                 TutorialStepResponse currentStep);
}
