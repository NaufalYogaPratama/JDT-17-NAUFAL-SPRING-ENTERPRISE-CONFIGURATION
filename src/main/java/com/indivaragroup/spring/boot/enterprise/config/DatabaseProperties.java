package com.indivaragroup.spring.boot.enterprise.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "database")
public record DatabaseProperties(
        @NotBlank(message = "Host is mandatory") String host,
        @NotNull(message = "Port is mandatory")
        @Min(value = 1, message = "Port must be at least 1")
        @Max(value = 65535, message = "Port must be at most 65535") Integer port,
        @NotBlank(message = "Username is mandatory") String username,
        @NotBlank(message = "Password is mandatory") String password
) {}
