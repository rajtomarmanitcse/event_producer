package com.mq.producer.service;

import com.mq.producer.model.Event;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.Callable;

public class ProductGenerateTask implements Callable<Integer> {
    String productCode;
    SuccessEventPublisher successEventPublisher;
    ErrorEventPublisher errorEventPublisher;
    List<Integer> productCodeList;

    public ProductGenerateTask(String productCode, SuccessEventPublisher successPublisher, ErrorEventPublisher errorPublisher, List<Integer> productCodeList) {
        this.productCode = productCode;
        this.successEventPublisher = successPublisher;
        this.errorEventPublisher = errorPublisher;
        this.productCodeList = productCodeList;
    }

    @Override
    public Integer call() throws Exception {
        int hashCode = Thread.currentThread().hashCode();
        String msg = "success";
        if(hashCode % 5 == 1) {
            msg = "missing Price Data";
        }else if(hashCode % 5 == 2) {
            msg = "missing market data";
        }else if(hashCode % 5 == 3) {
            msg = "missing Proforma data";
        }else if(hashCode % 5 == 4) {
            msg = "Technical Error";
        }

        Event event = new Event(
                Instant.now(), productCode,
                productCodeList, "VALIDATE_INPUT", "ValidationError", "Missing price"
        );
        if(hashCode % 5 == 0) {
            successEventPublisher.sendSuccess(event);
            return 1;
        }else {
            errorEventPublisher.sendError(event);
            return -1;
        }
    }
}
