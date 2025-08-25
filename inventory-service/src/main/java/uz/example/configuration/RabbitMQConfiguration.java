package uz.example.configuration;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.RabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfiguration {

    @Value("${spring.rabbitmq.order-created-queue}")
    private String orderCreatedQueue;

    @Value("${spring.rabbitmq.order-exchange}")
    private String orderExchange;

    @Value("${spring.rabbitmq.inventory-exchange}")
    private String inventoryExchange;

    @Value("${spring.rabbitmq.order-created-routing}")
    private String orderCreatedRouting;

    @Value("${spring.rabbitmq.stock-insufficient-routing}")
    private String insufficientRouting;

    @Value("${spring.rabbitmq.stock-insufficient-queue}")
    private String stockInsufficientQueue;

    @Value("${spring.rabbitmq.report-queue}")
    private String reportQueue;

    @Value("${spring.rabbitmq.report-exchange}")
    private String reportExchange;

    @Value("${spring.rabbitmq.report-routing}")
    private String reportRouting;

    @Value("${spring.rabbitmq.dlq-argument}")
    private String withArgument;

    @Value("${spring.rabbitmq.dlq}")
    private String dlq;

    @Value("${spring.rabbitmq.order-exchange}.dlq")
    private String dlqExchange;

    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(orderExchange);
    }

    @Bean
    public TopicExchange inventoryExchange() {
        return new TopicExchange(inventoryExchange);
    }

    @Bean
    public TopicExchange reportExchange() {
        return new TopicExchange(reportExchange);
    }

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(dlqExchange);
    }

    @Bean
    public Queue orderCreatedQueue() {
        return QueueBuilder.durable(orderCreatedQueue)
                .withArgument(withArgument, dlqExchange)
                .build();
    }

    @Bean
    public Queue stockInsufficientQueue() {
        return new Queue(stockInsufficientQueue, true);
    }

    @Bean
    public Queue reportQueue() {
        return new Queue(reportQueue, false);
    }


    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(dlq).build();
    }

    @Bean
    public Binding bindingOrderCreated() {
        return BindingBuilder.bind(orderCreatedQueue()).to(orderExchange()).with(orderCreatedRouting);
    }

    @Bean
    public Binding bindingStockInsufficient() {
        return BindingBuilder.bind(stockInsufficientQueue()).to(inventoryExchange()).with(insufficientRouting);
    }

    @Bean
    public Binding bindingReport() {
        return BindingBuilder.bind(reportQueue()).to(reportExchange()).with(reportRouting);
    }

    @Bean
    public Binding dlqBinding() {
        return BindingBuilder.bind(deadLetterQueue()).to(fanoutExchange());
    }

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }


//    @Bean
//    public RetryOperationsInterceptor retryInterceptor() {
//
//        RetryTemplate retryTemplate = new RetryTemplate();
//
//        ExceptionClassifierRetryPolicy exceptionPolicy = getRetryPolicy();
//
//
//        retryTemplate.setRetryPolicy(exceptionPolicy);
//
//        ExponentialBackOffPolicy exponentialBackOffPolicy = new ExponentialBackOffPolicy();
//        exponentialBackOffPolicy.setInitialInterval(initialInterval);
//        exponentialBackOffPolicy.setMultiplier(multiplier);
//
//        retryTemplate.setBackOffPolicy(exponentialBackOffPolicy);
//
//        return RetryInterceptorBuilder.stateless().retryOperations(retryTemplate).build();
//
//    }
//
//    @NotNull
//    private ExceptionClassifierRetryPolicy getRetryPolicy() {
//
//        ExceptionClassifierRetryPolicy exceptionPolicy = new ExceptionClassifierRetryPolicy();
//
//        NeverRetryPolicy neverRetryPolicy = new NeverRetryPolicy();
//
//        SimpleRetryPolicy simpleRetryPolicy = new SimpleRetryPolicy(
//                maxAttempts,
//                Collections.singletonMap(Exception.class, true),
//                true
//
//        );
//
//        exceptionPolicy.setExceptionClassifier(e -> {
//            Throwable cause = e;
//            while (cause != null) {
//                if (cause instanceof InsufficientProducts) {
//                    return neverRetryPolicy;
//                }
//                cause = cause.getCause();
//            }
//            return simpleRetryPolicy;
//        });
//
//        return exceptionPolicy;
//    }

    @Bean
    public RabbitListenerContainerFactory<?> rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            Jackson2JsonMessageConverter jsonMessageConverter) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);

        factory.setMessageConverter(jsonMessageConverter);
        factory.setDefaultRequeueRejected(false);

        return factory;
    }
}
