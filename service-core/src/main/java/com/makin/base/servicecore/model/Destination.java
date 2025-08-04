package com.makin.base.servicecore.model;

import lombok.Getter;


@Getter
public enum Destination {

    NOTIFICATION_SERVICE("notification-service"),
    HOTEL_SERVICE("hotel-service"),
    RESERVATION_SERVICE("reservation-service");

    private final String serviceName;
    Destination(String serviceName) {
        this.serviceName = serviceName;
    }
}
