package com.mq.producer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Event implements Serializable {
    private Instant timestamp;
    private String productId;
    private Integer indexId;
    private String cronStep;
    private String errorType;
    private String message;
}
