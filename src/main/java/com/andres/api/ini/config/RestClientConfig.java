package com.andres.api.ini.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

@Configuration
public class RestClientConfig {

   @Bean
  RestClient giphyRestClient(RestClient.Builder builder,
                             @Value("${external.giphy.base-url}") String baseUrl) {
    return builder
        .baseUrl(baseUrl)                 // e.g. https://api.giphy.com/v1/gifs
        .requestFactory(new JdkClientHttpRequestFactory()) // or Apache HttpClient5
        .build();
  }
}
