package org.digi2nomad.securesoapgateway.spring;

import org.digi2nomad.securesoapgateway.web.interceptor.SecureSoapGatewayInterceptor;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@EnableWebMvc
@Configuration
@ComponentScan("org.digi2nomad.securesoapgateway.web.controller")
public class SecureSoapGatewayConfig implements WebMvcConfigurer {
	
    public SecureSoapGatewayConfig() {
        super();
    }

    @Override
    public void addInterceptors(final InterceptorRegistry registry) {
        registry.addInterceptor(new SecureSoapGatewayInterceptor());
    }
}
