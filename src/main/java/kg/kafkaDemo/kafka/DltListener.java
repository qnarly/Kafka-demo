package kg.kafkaDemo.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DltListener {

    @KafkaListener(topics = "demo-topic-dlt", groupId = "demo-dlt-group" )
    public void consumeDltMessage(byte[] message){
        log.error("Received message from DLT: {}", new String(message));
    }

}
