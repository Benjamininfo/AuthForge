package com.auth.authForge.auth.securities;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "security")
public class EndpointSecurityProperties {
    private List<String> publicPaths;
    private List<String> userPaths;
    private List<String> adminPaths;
}
