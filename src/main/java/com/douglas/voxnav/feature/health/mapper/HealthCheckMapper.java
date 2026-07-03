package com.douglas.voxnav.feature.health.mapper;

import com.douglas.voxnav.feature.health.dto.response.HealthCheckResponse;
import com.douglas.voxnav.feature.health.entity.HealthCheckLog;
import com.douglas.voxnav.shared.config.MapStructCentralConfig;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface HealthCheckMapper {

    HealthCheckResponse toResponse(HealthCheckLog entity);

    List<HealthCheckResponse> toResponseList(List<HealthCheckLog> entities);
}
