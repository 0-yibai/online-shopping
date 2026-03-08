package com.shopping.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfiguration {
//    @Bean("browseExchange")  //定义交换机Bean，可以很多个
//    public Exchange exchange(){
//        return ExchangeBuilder
//                .directExchange("browse.direct")
//                .durable(true)
//                .build();
//    }
//
//    @Bean("browseQueue")     //定义消息队列
//    public Queue queue(){
//        return QueueBuilder
//                .durable("browse")
//                .build();
//    }
//
//    @Bean("binding")
//    public Binding binding(@Qualifier("browseExchange") Exchange exchange,
//                           @Qualifier("browseQueue") Queue queue){
//        //将我们刚刚定义的交换机和队列进行绑定
//        return BindingBuilder
//                .bind(queue)   //绑定队列
//                .to(exchange)  //到交换机
//                .with("browse-by-account")   //使用自定义的routingKey
//                .noargs();
//    }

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

    @Bean("newShopExchange")
    public Exchange newShopExchange(){
        return ExchangeBuilder
                .directExchange("new-shop.direct")
                .durable(true)
                .build();
    }

    @Bean("newShopQueue")
    public Queue newShopQueue(){
        return QueueBuilder
                .durable("new-shop")
                .build();
    }

    @Bean("newShopBinding")
    public Binding newShopBinding(@Qualifier("newShopExchange") Exchange exchange,
                           @Qualifier("newShopQueue") Queue queue){
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with("open-new-shop")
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