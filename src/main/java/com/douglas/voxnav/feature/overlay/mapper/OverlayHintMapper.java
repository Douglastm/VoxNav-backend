package com.douglas.voxnav.feature.overlay.mapper;

import com.douglas.voxnav.feature.overlay.dto.request.CreateOverlayHintRequest;
import com.douglas.voxnav.feature.overlay.dto.response.OverlayHintResponse;
import com.douglas.voxnav.feature.overlay.entity.OverlayHint;
import com.douglas.voxnav.shared.config.MapStructCentralConfig;
import com.douglas.voxnav.shared.mapper.BaseMapper;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface OverlayHintMapper extends BaseMapper<OverlayHint, CreateOverlayHintRequest, OverlayHintResponse> {

    List<OverlayHintResponse> toResponseList(List<OverlayHint> entities);
}
