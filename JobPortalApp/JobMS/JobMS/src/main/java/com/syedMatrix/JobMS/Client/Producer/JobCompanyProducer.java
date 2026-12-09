package com.syedMatrix.JobMS.Client.Producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class JobCompanyProducer {
    private final RabbitTemplate rabbitTemplate;
    public JobCompanyProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate=rabbitTemplate;
    }
    public void sendMessage(String ms){
        rabbitTemplate.convertAndSend("companyJobQueue",ms);
    }
}
