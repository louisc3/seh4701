package com.evseminar.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Register the Admin IP Filter to only apply to /admin/* paths.
 */
@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<AdminIpFilter> adminIpFilterRegistration(AdminIpFilter filter) {
        FilterRegistrationBean<AdminIpFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(filter);
        registration.addUrlPatterns("/admin/*");
        registration.setName("adminIpFilter");
        registration.setOrder(1);  // High priority
        return registration;
    }
}