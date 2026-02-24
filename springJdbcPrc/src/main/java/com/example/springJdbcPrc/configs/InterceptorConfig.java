package com.example.springJdbcPrc.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.springJdbcPrc.interceptors.LoggingInterceptor;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer  {
	
	@Autowired
	LoggingInterceptor loggingInterceptor;
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		// TODO Auto-generated method stub
		registry.addInterceptor(loggingInterceptor)
		.addPathPatterns("/api/**");
	}
	
}
