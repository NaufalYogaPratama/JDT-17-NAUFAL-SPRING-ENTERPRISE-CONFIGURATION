package com.indivaragroup.spring.boot.enterprise.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "mail")
public record MailProperties(
        boolean enabled,
        String host,
        Integer port
) {
    public MailProperties {
        if (enabled) {
            if (host == null || host .isBlank()) {
                throw new IllegalArgumentException("Mail host is mandatory when mail is enabled");
            }
            if (port == null) {
                throw new IllegalArgumentException("Mail port is mandatory when mail is enabled");
            }
        }
    }
}
