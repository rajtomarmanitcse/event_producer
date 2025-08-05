package com.mq.producer.service;

import com.mq.producer.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ErrorEventPublisher errorPublisher;

    private final SuccessEventPublisher successPublisher;

    public ProductResponse generate(List<String> productCodeList) {
        int success = 0;
        int fail = 0;

        if (productCodeList.isEmpty()) {
            return new ProductResponse(0);
        }

        try {
            ExecutorService executor = Executors.newFixedThreadPool(50);
            final ExecutorCompletionService completionService = new ExecutorCompletionService<>(executor);
            for (String productCode : productCodeList) {
                completionService.submit(new ProductGenerateTask(productCode, successPublisher, errorPublisher));
            }

            for (int i = 0; i < productCodeList.size(); i++) {
                Future future = completionService.take();
                Integer errorCount = (Integer) future.get();

                fail += errorCount;
            }

            return new ProductResponse(fail);
        }catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }
}
