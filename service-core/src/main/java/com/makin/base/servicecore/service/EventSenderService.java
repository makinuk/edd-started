package com.makin.base.servicecore.service;

import com.makin.base.servicecore.model.BaseQueueEvent;
import com.makin.base.servicecore.model.Destination;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.support.MessageBuilder;

@RequiredArgsConstructor
public class EventSenderService {
    private final KafkaTemplate<String, BaseQueueEvent> kafkaTemplate;
    private final String sourceName;


    public <T extends BaseQueueEvent> void to(T body, Destination... destinations) {
        for (Destination destination : destinations) {

            kafkaTemplate.send(MessageBuilder
                    .withPayload(body)
                    .setHeader(KafkaHeaders.TOPIC, destination.getServiceName())
                    .build());
        }
    }
}
