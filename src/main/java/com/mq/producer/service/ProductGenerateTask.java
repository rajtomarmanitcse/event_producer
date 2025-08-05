package com.mq.producer.service;

import com.mq.producer.model.Event;

import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;

public class ProductGenerateTask implements Callable<Integer> {
    String productCode;
    SuccessEventPublisher successEventPublisher;
    ErrorEventPublisher errorEventPublisher;

    public ProductGenerateTask(String productCode, SuccessEventPublisher successPublisher, ErrorEventPublisher errorPublisher) {
        this.productCode = productCode;
        this.successEventPublisher = successPublisher;
        this.errorEventPublisher = errorPublisher;
    }

    @Override
    public Integer call() throws Exception {
        int hashCode = Thread.currentThread().hashCode();
        int error = 0;
        for(int i = 0;i<hashCode%9+1;i++) {
            Random random = new Random();
            int indexCode = 100000 + random.nextInt(900000);
            String msg = "success";
            if (indexCode % 5 == 1) {
                msg = "missing Price Data";
            } else if (indexCode % 5 == 2) {
                msg = "missing market data";
            } else if (indexCode % 5 == 3) {
                msg = "missing Proforma data";
            } else if (indexCode % 5 == 4) {
                msg = "Technical Error";
            }

            Event event = new Event(
                    Instant.now(), productCode,
                    indexCode, "VALIDATE_INPUT", "ValidationError", msg
            );
            if (indexCode % 5 == 0) {
                successEventPublisher.sendSuccess(event);
            } else {
                errorEventPublisher.sendError(event);
                error++;
            }
        }
        return error;
    }
}
