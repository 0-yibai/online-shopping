package com.shopping.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfiguration {

    @Bean("accountExchange")
    public Exchange accountExchange(){
        return ExchangeBuilder
                .directExchange("account.direct")
                .durable(true)
                .build();
    }

    @Bean("accountQueue")
    public Queue accountQueue(){
        return QueueBuilder
                .durable("account")
                .build();
    }

    @Bean("accountBinding")
    public Binding accountBinding(@Qualifier("accountExchange") Exchange exchange,
                           @Qualifier("accountQueue") Queue queue){
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with("get-account-bo")
                .noargs();
    }

    @Bean("productListExchange")
    public Exchange productListExchange() {
        return ExchangeBuilder
                .directExchange("product-list.direct")
                .durable(true)
                .build();
    }

    @Bean("productListQueue")
    public Queue productListQueue(){
        return QueueBuilder
                .durable("product-list")
                .build();
    }

    @Bean("productListBinding")
    public Binding productListBinding(@Qualifier("productListExchange") Exchange exchange,
                                  @Qualifier("productListQueue") Queue queue){
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with("get-product-list")
                .noargs();
    }

    @Bean("browseExchange")
    public Exchange browseExchange() {
        return ExchangeBuilder
                .directExchange("browse.direct")
                .durable(true)
                .build();
    }

    @Bean("browseQueue")
    public Queue browseQueue(){
        return QueueBuilder
                .durable("search-product")
                .build();
    }

    @Bean("browseBinding")
    public Binding browseBinding(@Qualifier("browseExchange") Exchange exchange,
                                      @Qualifier("browseQueue") Queue queue){
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with("search-product")
                .noargs();
    }
}