package com.hospitalizacionapi.hospitalizacionapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.hospitalizacionapi.hospitalizacionapi.config.security.AccessControllerInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final AccessControllerInterceptor accessControllerInterceptor;

    public WebConfig(AccessControllerInterceptor accessControllerInterceptor) {
        this.accessControllerInterceptor = accessControllerInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(accessControllerInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/login", "/api/logout");
    }
}
