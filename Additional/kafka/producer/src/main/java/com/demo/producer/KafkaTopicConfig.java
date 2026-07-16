package com.demo.producer;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//This file have the configuration for the creation of new topic.
@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic createMyTopic() {
        return new NewTopic("my-new-topic-2", 3, (short) 1);
    }
}
