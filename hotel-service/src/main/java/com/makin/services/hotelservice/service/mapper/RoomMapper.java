package com.makin.services.hotelservice.service.mapper;

import com.makin.services.hotelservice.entity.Hotel;
import com.makin.services.hotelservice.entity.Room;
import com.makin.services.hotelservice.model.RoomReq;
import com.makin.services.hotelservice.service.dto.RoomDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    Room toEntity(RoomReq req);
    @Mapping(source = "hotelId", target = "hotelId")
    Room toEntity(RoomReq req,Long hotelId);
    RoomDto toDto(Room entity);
    List<RoomDto> toDto(List<Room> entity);
}
