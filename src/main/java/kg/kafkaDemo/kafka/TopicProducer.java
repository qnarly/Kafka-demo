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

    private final KafkaTemplate<String, MessageDto> kafkaTemplate;

    public void sendMessage(MessageDto messageDto) {
        log.info("Sending message to topic: '{}'", TOPIC_NAME);
        kafkaTemplate.send(TOPIC_NAME, messageDto);
        log.info("Message sent successfully");
    }
}
