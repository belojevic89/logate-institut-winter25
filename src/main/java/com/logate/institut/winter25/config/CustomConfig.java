package com.logate.institut.winter25.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "custom")
@Getter
@Setter
public class CustomConfig {

    public String username;
    public String password;
    public String url;
    public Integer age;
    public String token;
}
