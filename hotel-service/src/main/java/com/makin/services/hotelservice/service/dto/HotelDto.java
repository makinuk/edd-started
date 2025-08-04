package com.makin.services.hotelservice.service.dto;

import lombok.Data;

@Data
public class HotelDto {
    private Integer id;
    private String name;
    private String address;
    private Integer starRating;
}
