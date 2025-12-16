package com.jao.config;

import static com.jao.common.KafkaConfigProperties.SKY_RESERVA_EVENTS_TOPIC;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.serializer.JsonSerializer;

import com.jao.events.ReservaCreadaEvent;

@Configuration
public class KafkaConfig {


    @Bean
    public NewTopic createTransactionTopic() {
        return new NewTopic(SKY_RESERVA_EVENTS_TOPIC, 3, (short) 1);
    }

    @Bean
    public KafkaTemplate<String, ReservaCreadaEvent> reservaKafkaTemplate() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        
        DefaultKafkaProducerFactory<String, ReservaCreadaEvent> factory =
                new DefaultKafkaProducerFactory<>(props);
        return new KafkaTemplate<>(factory);
    }

}
