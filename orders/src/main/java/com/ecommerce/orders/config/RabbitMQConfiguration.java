package com.ecommerce.orders.config;

//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.springframework.amqp.core.*;
//import org.springframework.amqp.rabbit.connection.ConnectionFactory;
//import org.springframework.amqp.rabbit.core.RabbitAdmin;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
//import org.springframework.amqp.support.converter.MessageConverter;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class RabbitMQConfiguration {
//
//
//    //*******You Don't need Config File once you start using Spring Cloud Stream**************//
//
//    @Value("${rabbitmq.queue.name}")
//    private String queueName;
//
//    @Value("${rabbitmq.exchange.name}")
//    private String exchangeName;
//
//    @Value("${rabbitmq.routing.key}")
//    private String routingKey;
//
//    @Bean
//    public Queue queue() {
//        return QueueBuilder.durable(queueName).build();
//    }
//    @Bean
//    public TopicExchange exchange() {
//        return ExchangeBuilder.topicExchange(exchangeName)
//                .durable(true)
//                .build();
//    }
//
//    @Bean
//    public Binding binding(Queue queue, TopicExchange exchange) {
//        return  BindingBuilder.bind(queue).to(exchange).with(routingKey);
//    }
//
//    public AmqpAdmin amqpAdmin(ConnectionFactory connectionFactory) {
//        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
//        admin.setAutoStartup(true);
//        return admin;
//    }
//
//    @Bean
//    public MessageConverter messageConverter(ObjectMapper objectMapper) {
//        return new JacksonJsonMessageConverter(String.valueOf(objectMapper));
//    }
//
//    @Bean
//    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
//                                            MessageConverter messageConverter) {
//        RabbitTemplate template = new RabbitTemplate(connectionFactory);
//        template.setMessageConverter(messageConverter);
//        template.setExchange(exchangeName);
//        return template;
//    }
//}
