package com.mq.producer.service;

import com.mq.producer.dto.ProductResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ErrorEventPublisher errorPublisher;

    @Autowired
    private SuccessEventPublisher successPublisher;

    public ProductResponse generate(List<String> productCodeList) {
        int success = 0;
        int fail = 0;

        if (productCodeList.isEmpty()) {
            return new ProductResponse(0,0,0);
        }

        try {
            ExecutorService executor = Executors.newFixedThreadPool(50);
            final ExecutorCompletionService completionService = new ExecutorCompletionService<>(executor);
            List<Integer> indexIds = productCodeList.stream().map(String::hashCode).collect(Collectors.toList());
            for (String productCode : productCodeList) {
                completionService.submit(new ProductGenerateTask(productCode, successPublisher, errorPublisher, indexIds));
            }

            for (int i = 0; i < productCodeList.size(); i++) {
                Future future = completionService.take();
                Integer isSuccessful = (Integer) future.get();

                if(isSuccessful == 1){
                    success++;
                }else{
                    fail++;
                }

            }

            return new ProductResponse(success,fail,success+fail);
        }catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }
}
