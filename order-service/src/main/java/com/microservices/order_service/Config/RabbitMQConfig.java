package com.microservices.order_service.Config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.queue.order.name}")
    private String order_queue;

    @Value("${rabbitmq.exchange.name}")
    private String order_exchange;

    @Value("${rabbitmq.binding.key}")
    private String orderRoutingKey;

    @Value("${rabbitmq.queue.email.name}")
    private String email_queue;

    @Value("${rabbitmq.binding.email.key}")
    private String emailRoutingKey;

    @Bean
    public Queue orderQueue() {
        return new Queue(order_queue);
    }

    @Bean
    public Queue emailQueue() {
        return new Queue(email_queue);
    }

    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(order_exchange);
    }

    @Bean
    public Binding binding(){
        return BindingBuilder
                .bind(orderQueue())
                .to(orderExchange())
                .with(orderRoutingKey);
    }

    @Bean
    public Binding emailBinding(){
        return BindingBuilder
                .bind(emailQueue())
                .to(orderExchange())
                .with(emailRoutingKey);
    }

    @Bean
    public MessageConverter converter(){
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter());
        return rabbitTemplate;
    }
}
