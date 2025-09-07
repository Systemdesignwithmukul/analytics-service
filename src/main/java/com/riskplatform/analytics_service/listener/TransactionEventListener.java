package com.riskplatform.analytics_service.listener;

import com.riskplatform.transaction.avro.TransactionEvent;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Log4j2
@Service
public class TransactionEventListener {

    @KafkaListener(topics = "${spring.kafka.transaction-events.topic}",groupId = "${spring.kafka.consumer.group-id}" )
    public void consumerTransactionEvent(TransactionEvent transactionEvent)
    {
        log.info("Received transaction event {}",transactionEvent);
    }
}
