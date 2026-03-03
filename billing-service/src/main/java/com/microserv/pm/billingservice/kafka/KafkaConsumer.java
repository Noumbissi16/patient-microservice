package com.microserv.pm.billingservice.kafka;

import billing.events.BillingAccountEvent;
import com.google.protobuf.InvalidProtocolBufferException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumer {

    @KafkaListener(topics = "billing-account", groupId = "billing-service")
    public void consumeEvent(byte[] event) {
        try {
            BillingAccountEvent billingAccountEvent = BillingAccountEvent.parseFrom(event);
            log.info("BillingAccountEvent received : [PatientId: {}, Name: {}, Email: {}, EventType: {}]",
                    billingAccountEvent.getPatientId(),
                    billingAccountEvent.getName(),
                    billingAccountEvent.getEmail(),
                    billingAccountEvent.getEventType()
            );
        } catch (InvalidProtocolBufferException e) {
            log.error("Error parsing BillingAccountEvent: {}", e.getMessage());
        }
    }
}
