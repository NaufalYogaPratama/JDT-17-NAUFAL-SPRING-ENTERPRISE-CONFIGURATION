package com.indivaragroup.spring.boot.enterprise.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "company")
public record CompanyProperties(
        @NotBlank(message = "Company code is mandatory") String code,
        @NotBlank(message = "Company name is mandatory") String name,
        @NotBlank(message = "Timezone code is mandatory") String timezone
) {

}
