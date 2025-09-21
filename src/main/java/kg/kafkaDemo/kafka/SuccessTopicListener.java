package kg.kafkaDemo.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class SuccessTopicListener {

    @KafkaListener(topics = "success-topic", groupId = "success-group")
    public void consumeSuccessMessage(String message) {
        log.info("!!! SUCCESS LISTENER RECEIVED REPORT: '{}'", message);
    }
}
