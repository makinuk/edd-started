package com.makin.base.servicecore.service;

import com.makin.base.servicecore.model.BaseQueueEvent;
import com.makin.base.servicecore.model.Destination;
import com.makin.base.servicecore.model.events.ReservationCreatedEvent;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;

class EventSenderServiceTest {

    @Test
    void appNameAndTopics() {
        KafkaTemplate<String, BaseQueueEvent> kafkaTemplate = Mockito.mock(KafkaTemplate.class);
        EventSenderService service = new EventSenderService(kafkaTemplate, Destination.RESERVATION_SERVICE.getServiceName());

        ReservationCreatedEvent event = ReservationCreatedEvent.builder()
                .reservationId(1L)
                .checkInDate(LocalDate.now())
                .checkOutDate(LocalDate.now())
                .guestName("Demo User")
                .hotelId(1L)
                .roomId(1L)
                .build();

        service.to(event, Destination.NOTIFICATION_SERVICE);

        ArgumentCaptor<Message<?>> messageCaptor = ArgumentCaptor.forClass(Message.class);
        verify(kafkaTemplate).send(messageCaptor.capture());

        Message<?> sentMessage = messageCaptor.getValue();

        assertThat(sentMessage.getHeaders().get(KafkaHeaders.TOPIC))
                .isEqualTo("notification-service");

        assertThat(sentMessage.getPayload())
                .isInstanceOf(ReservationCreatedEvent.class)
                .isEqualTo(event);
    }
}