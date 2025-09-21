package kg.kafkaDemo.kafka;

import kg.kafkaDemo.dto.MessageDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TopicProducer {

    private final String TOPIC_NAME = "demo-topic";
    private final String SUCCESS_TOPIC_NAME = "success-topic";

    private final KafkaTemplate<String, MessageDto> kafkaTemplate;

    private final KafkaTemplate<String, String> stringKafkaTemplate;

    public void sendMessage(MessageDto messageDto) {
        log.info("Sending message to topic: '{}'", TOPIC_NAME);
        kafkaTemplate.send(TOPIC_NAME, messageDto);
        log.info("Message sent successfully");
    }

    public void sendRawMessage(String message) {
        log.info("Sending RAW message to topic: '{}'", TOPIC_NAME);
        stringKafkaTemplate.send(TOPIC_NAME, message);
        log.info("RAW message sent successfully");
    }

    public void sendSuccessReport(String originalAuthor) {
        String reportMessage = String.format("Successfully processed message from author: %s", originalAuthor);
        log.info("Sending success report to topic: '{}'", SUCCESS_TOPIC_NAME);
        stringKafkaTemplate.send(SUCCESS_TOPIC_NAME, reportMessage);
    }
}
