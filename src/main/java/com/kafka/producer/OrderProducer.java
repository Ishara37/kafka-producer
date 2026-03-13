package com.kafka.producer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
	 
    //Kafka template is a bean which will produce message on apache Kafka cluster - topic
	//who created apache kafka Template - > because of spring boot auto configure
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
    	//bootstrap-servers: localhost:9092,localhost:9094,localhost:9095
    	//topic name = order-topic
    	//message type = string ->
    	//key-serializer: org.apache.kafka.common.serialization.StringSerializer
        //value-serializer: org.apache.kafka.common.serialization.StringSerializer
    	for(int i=0;i<50000;i++) 
        kafkaTemplate.send("transaction-topic","Ishara",message+i);
        System.out.println("Message Sent: " + message);
    }
}