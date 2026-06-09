package com.indivaragroup.spring.boot.enterprise.startup;

import com.indivaragroup.spring.boot.enterprise.config.CompanyProperties;
import com.indivaragroup.spring.boot.enterprise.config.DatabaseProperties;
import com.indivaragroup.spring.boot.enterprise.config.FeatureProperties;
import com.indivaragroup.spring.boot.enterprise.config.MailProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class StartupReportRunner implements CommandLineRunner {
    private final Environment environment;
    private final CompanyProperties companyProperties;
    private final DatabaseProperties databaseProperties;
    private final FeatureProperties featureProperties;
    private final MailProperties mailProperties;

    @Override
    public void run(String... args) throws Exception{
        String activeProfile = Arrays.stream(environment.getActiveProfiles()).findFirst().orElse("default");
        String envDisplay = activeProfile.toUpperCase();

        System.out.println("===================================");
        System.out.println("Environment : " + envDisplay);
        System.out.println("Company     : " + companyProperties.name());
        System.out.println("Timezone    : " + companyProperties.timezone());
        System.out.println();
        System.out.println("Database");
        System.out.println("---------");
        System.out.println("Host            : " + databaseProperties.host());
        System.out.println("Port            : " + databaseProperties.port());
        System.out.println("Password        : " + maskSecret(databaseProperties.password()));
        System.out.println();
        System.out.println("Features");
        System.out.println("---------");
        System.out.println("Attendance      : " + formatEnabled(featureProperties.attendance()));
        System.out.println("Direct Selling  : " + formatEnabled(featureProperties.directSelling()));
        System.out.println("Loyalty         : " + formatEnabled(featureProperties.loyalty()));
        System.out.println();
        System.out.println("Mail            : " + formatEnabled(mailProperties.enabled()));
        System.out.println("===================================");
    }

    private String formatEnabled(boolean enabled) {
        return enabled? "ENABLED" : "DISABLED";
    }

    private String maskSecret(String secret) {
        if (secret == null || secret.isEmpty()) {
            return "";
        }
        return "*".repeat((secret.length()));
    }

}
