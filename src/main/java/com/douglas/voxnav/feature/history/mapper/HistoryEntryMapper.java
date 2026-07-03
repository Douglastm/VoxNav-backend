package com.douglas.voxnav.feature.history.mapper;

import com.douglas.voxnav.feature.history.dto.response.HistoryEntryResponse;
import com.douglas.voxnav.feature.history.entity.HistoryEntry;
import com.douglas.voxnav.shared.config.MapStructCentralConfig;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface HistoryEntryMapper {

    HistoryEntryResponse toResponse(HistoryEntry entity);

    List<HistoryEntryResponse> toResponseList(List<HistoryEntry> entities);
}
