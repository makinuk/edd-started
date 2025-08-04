package com.makin.services.hotelservice.service.mapper;

import com.makin.services.hotelservice.entity.Hotel;
import com.makin.services.hotelservice.model.HotelReq;
import com.makin.services.hotelservice.service.dto.HotelDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotelMapper {
    Hotel toEntity(HotelReq req);
    HotelDto toDto(Hotel entity);
}
