package com.mq.producer.controller;


import com.mq.producer.dto.ProductRequest;
import com.mq.producer.dto.ProductResponse;
import com.mq.producer.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producer/api/v1")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping("/generate")
    public ResponseEntity<?> generate(@RequestBody ProductRequest req) {
        if(req == null || req.getProductCodes() == null) {
            return ResponseEntity.badRequest().body("Please enter product code list");
        }
        ProductResponse response = service.generate(req.getProductCodes());
        if(response == null) {
            return ResponseEntity.badRequest().body("Please enter product code list");
        }else{
            return ResponseEntity.ok(response);
        }
    }

}
