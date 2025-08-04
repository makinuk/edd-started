package com.makin.services.reservationservice.service.mapper;

import com.makin.services.reservationservice.entity.Reservation;
import com.makin.services.reservationservice.model.ReservationReq;
import com.makin.services.reservationservice.service.dto.ReservationDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReservationMapper {
    Reservation toEntity(ReservationReq req);
    ReservationDto toDto(Reservation entity);
    List<ReservationDto> toDto(List<Reservation> entityList);
}
