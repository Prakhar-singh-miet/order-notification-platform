package com.example.order.service.config;

import org.apache.activemq.broker.BrokerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BrokerConfig {

    @Bean(initMethod ="start",destroyMethod = "stop")
    public BrokerService broker() throws Exception{
        BrokerService broker=new BrokerService();
          broker.setBrokerName("order-broker");
          broker.addConnector("tcp://0.0.0.0:61616");
          broker.setPersistent(false);
          broker.setUseJmx(false);
          return broker;

    }
}
