package com.makin.services.reservationservice.service.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationDto {
    private Long id;
    private Long hotelId;
    private Long roomId;
    private String userId;
    private String guestName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
}
