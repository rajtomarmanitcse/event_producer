package com.mq.producer.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class Event implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Instant timestamp;
    private String productId;
    private List<Integer> indexId;
    private String cronStep;
    private String errorType;
    private String message;


    // getters and setters
}
