package kg.kafkaDemo.controller;

import kg.kafkaDemo.dto.MessageDto;
import kg.kafkaDemo.kafka.TopicProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api")
public class KafkaController {

    private final TopicProducer producer;

    @PostMapping("send")
    public String sendMessage(@RequestBody MessageDto messageDto) {
        producer.sendMessage(messageDto);
        return "Message sent successfully";
    }

}
