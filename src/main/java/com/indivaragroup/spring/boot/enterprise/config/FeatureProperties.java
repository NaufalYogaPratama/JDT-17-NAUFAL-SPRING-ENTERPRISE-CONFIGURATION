package com.indivaragroup.spring.boot.enterprise.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "features")
public record FeatureProperties(
        boolean attendance,
        boolean directSelling,
        boolean loyalty
) {
}
