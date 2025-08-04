package com.makin.services.notificationservice.service.listener;

import com.makin.base.servicecore.model.BaseQueueEvent;
import com.makin.base.servicecore.model.events.ReservationCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ReservationListener {


    @EventListener(ReservationCreatedEvent.class)
    public void reservationCreated(ReservationCreatedEvent event) {
        log.info("!!!New Reservation Event Received -> {}", event);

        log.info("!!!Sending email to hotel management: Guest {} booked room {} (Hotel ID: {}) from {} to {}",
                event.getGuestName(),
                event.getRoomId(),
                event.getHotelId(),
                event.getCheckInDate(),
                event.getCheckOutDate());
    }

}
