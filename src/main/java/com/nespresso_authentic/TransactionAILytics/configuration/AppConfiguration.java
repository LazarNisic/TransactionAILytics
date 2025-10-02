package com.nespresso_authentic.TransactionAILytics.configuration;

import java.io.Serializable;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "app")
@Data
@EnableSpringDataWebSupport(pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
public class AppConfiguration implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<String> swaggerUrls;

}
