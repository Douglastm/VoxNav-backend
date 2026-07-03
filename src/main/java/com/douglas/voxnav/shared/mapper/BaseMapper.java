package com.douglas.voxnav.shared.mapper;

public interface BaseMapper<ENTITY, REQUEST, RESPONSE> {

    ENTITY toEntity(REQUEST request);

    RESPONSE toResponse(ENTITY entity);
}
