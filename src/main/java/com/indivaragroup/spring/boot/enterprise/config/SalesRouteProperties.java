package com.indivaragroup.spring.boot.enterprise.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "sales.route")
public record SalesRouteProperties(
        @NotNull(message =  "Max outlet per route is mandatory")
        @Min(value = 50, message = "Minimum max-outlet-per-route is 50")
        @Max(value = 500, message = "Maximum max-outlet-per-route is 500")
        Integer maxOutletPerRoute
) {
}
