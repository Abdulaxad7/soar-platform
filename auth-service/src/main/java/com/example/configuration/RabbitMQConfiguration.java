package com.example.configuration;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfiguration {

    @Value("${spring.rabbitmq.report-queue}")
    public String reportQueue;

    @Value("${spring.rabbitmq.report-exchange}")
    public String reportExchange;

    @Value("${spring.rabbitmq.report-routing}")
    private String reportRouting;


    @Bean
    public TopicExchange reportExchange() {
        return new TopicExchange(reportExchange);
    }

    @Bean
    public Queue reportQueue() {
        return new Queue(reportQueue, true);
    }

    @Bean
    public Binding reportBinding() {
        return BindingBuilder.bind(reportQueue()).to(reportExchange()).with(reportRouting);
    }

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }


}
