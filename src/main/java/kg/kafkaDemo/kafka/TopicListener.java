package kg.kafkaDemo.kafka;

import kg.kafkaDemo.dto.MessageDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TopicListener {

    private final TopicProducer producer;

    @KafkaListener(topics = "demo-topic", groupId = "demo-group")
    public void consumeMessage(MessageDto messageDto){
        log.info("Received message from topic: 'demo-topic'");
        log.info("Author: {}", messageDto.getAuthor());
        log.info("Content: {}", messageDto.getContent());

        log.info("Proccessing finished successfully. Sending success report...");
        producer.sendSuccessReport(messageDto.getAuthor());
    }

}
