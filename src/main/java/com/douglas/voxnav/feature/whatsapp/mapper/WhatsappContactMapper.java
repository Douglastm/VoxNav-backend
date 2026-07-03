package com.douglas.voxnav.feature.whatsapp.mapper;

import com.douglas.voxnav.feature.whatsapp.dto.request.CreateWhatsappContactRequest;
import com.douglas.voxnav.feature.whatsapp.dto.response.WhatsappContactResponse;
import com.douglas.voxnav.feature.whatsapp.entity.WhatsappContact;
import com.douglas.voxnav.shared.config.MapStructCentralConfig;
import com.douglas.voxnav.shared.mapper.BaseMapper;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface WhatsappContactMapper extends BaseMapper<WhatsappContact, CreateWhatsappContactRequest, WhatsappContactResponse> {

    List<WhatsappContactResponse> toResponseList(List<WhatsappContact> entities);
}
