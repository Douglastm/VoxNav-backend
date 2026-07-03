package com.douglas.voxnav.feature.session.mapper;

import com.douglas.voxnav.feature.session.dto.request.StartSessionRequest;
import com.douglas.voxnav.feature.session.dto.response.SessionResponse;
import com.douglas.voxnav.feature.session.entity.Session;
import com.douglas.voxnav.shared.config.MapStructCentralConfig;
import com.douglas.voxnav.shared.mapper.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface SessionMapper extends BaseMapper<Session, StartSessionRequest, SessionResponse> {
}
