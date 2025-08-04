package com.mq.producer.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProductRequest {
    private List<String> productCodes;
}
