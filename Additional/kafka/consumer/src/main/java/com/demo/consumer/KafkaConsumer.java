package com.demo.consumer;

//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
//@Component
//public class KafkaConsumer {
//
//    //Here two consumers are created with 2 unique groups, both Consumers can receive messages sent by the producers.
//    //There also a concept of consumer groups where you have multiple consumers in a single group, So if traffic is very high at a particular traffic then these multiple consumers will consume the traffic and a single consumer is not overwhelmed the traffic.
//
//    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
//    public void listen(String message) {
//        System.out.println("Received Message 1: " + message);
//    }
//
//    @KafkaListener(topics = "my-topic", groupId = "my-new-group-1")
//    public void listen1(String message) {
//
//            System.out.println("Received Message 2: " + message);
//    }
//
//
//    @KafkaListener(topics = "my-new-topic-2", groupId = "my-new-group-rider")
//    public void listenRiderLocation(RiderLocation location) {
//
//        System.out.println("Received Rider location: " + location.getRiderId() + ": " +location.getLatitude()+": " +location.getLongitude());
//    }
//}
