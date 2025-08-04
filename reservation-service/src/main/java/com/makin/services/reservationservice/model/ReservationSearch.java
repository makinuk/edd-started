package com.makin.services.reservationservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationSearch {
    private Long id;
    private Long hotelId;
    private Long roomId;
    private String userId;
    private String guestName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
}
