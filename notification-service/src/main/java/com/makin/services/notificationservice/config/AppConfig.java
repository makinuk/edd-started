package com.makin.services.notificationservice.config;


import com.makin.base.servicecore.config.EventMessageConfig;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(EventMessageConfig.class)
public class AppConfig {

}