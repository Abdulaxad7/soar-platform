package uz.example.configuration;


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

    @Value("${spring.rabbitmq.auth-report-queue}")
    public String authReportQueue;

    @Value("${spring.rabbitmq.auth-report-exchange}")
    public String authReportExchange;

    @Value("${spring.rabbitmq.auth-report-routing}")
    private String authReportRouting;


    @Value("${spring.rabbitmq.order-report-queue}")
    private String orderReportQueue;

    @Value("${spring.rabbitmq.order-report-exchange}")
    private String orderReportExchange;

    @Value("${spring.rabbitmq.order-report-routing}")
    private String orderReportRouting;

    @Value("${spring.rabbitmq.inventory-report-queue}")
    private String inventoryReportQueue;

    @Value("${spring.rabbitmq.inventory-report-exchange}")
    private String inventoryReportExchange;

    @Value("${spring.rabbitmq.inventory-report-routing}")
    private String inventoryReportRouting;


    @Bean
    public TopicExchange authReportExchange() {
        return new TopicExchange(authReportExchange);
    }

    @Bean
    public TopicExchange orderReportExchange() {
        return new TopicExchange(orderReportExchange);
    }

      @Bean
    public TopicExchange inventoryReportExchange() {
        return new TopicExchange(inventoryReportExchange);
    }


    @Bean
    public Queue authReportQueue() {
        return new Queue(authReportQueue, true);
    }

    @Bean
    public Queue orderReportQueue() {
        return new Queue(orderReportQueue, false);
    }

    @Bean
    public Queue inventoryReportQueue() {
        return new Queue(inventoryReportQueue, false);
    }


    @Bean
    public Binding authReportBinding() {
        return BindingBuilder.bind(authReportQueue()).to(authReportExchange()).with(authReportRouting);
    }

    @Bean
    public Binding orderReportBinding() {
        return BindingBuilder.bind(orderReportQueue()).to(orderReportExchange()).with(orderReportRouting);
    }

    @Bean
    public Binding inventoryReportBinding() {
        return BindingBuilder.bind(inventoryReportQueue()).to(inventoryReportExchange()).with(inventoryReportRouting);
    }

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
