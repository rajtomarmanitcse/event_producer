package com.mq.producer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductResponse {
    private Integer successProducts;
    private Integer errorProducts;
    private Integer totalProducts;
}
