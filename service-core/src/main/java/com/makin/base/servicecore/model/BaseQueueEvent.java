package com.makin.base.servicecore.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class BaseQueueEvent implements Serializable {
    private UUID messageId = UUID.randomUUID();
    private String source;
    private Boolean isRetry = false;
}