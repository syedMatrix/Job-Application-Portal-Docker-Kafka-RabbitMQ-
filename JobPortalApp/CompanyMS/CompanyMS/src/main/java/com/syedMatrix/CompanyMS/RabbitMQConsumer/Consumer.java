package com.syedMatrix.CompanyMS.RabbitMQConsumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {
    @RabbitListener(queues = "companyJobQueue")
    public void consume(String message){
        System.out.println("Message from RabbitMQ ");
    }
}
