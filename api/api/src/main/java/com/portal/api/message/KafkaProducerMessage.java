package com.portal.api.message;

import com.portal.api.dto.CarPostDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducerMessage {
    //metodo do propio kafka para envio de messangem, o primeiro parametro é a topic e o segundo é a mensagem
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    //Mensagem direcionada aos carros
    private static final String TOPIC = "car-posts-topic";

    public void sendMessage(CarPostDTO carPostDTO) {
        kafkaTemplate.send(TOPIC, String.valueOf(carPostDTO));
    }
}
