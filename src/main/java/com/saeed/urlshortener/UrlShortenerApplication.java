package com.saeed.urlshortener;

import com.saeed.urlshortener.url.controller.UrlController;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class UrlShortenerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrlShortenerApplication.class, args);
    }



    @Bean
    public List<ToolCallback> myTools(UrlController controller){
        return List.of(ToolCallbacks.from(controller));
    }
}
