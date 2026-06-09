package com.indivaragroup.spring.boot.enterprise;

import com.indivaragroup.spring.boot.enterprise.config.CompanyProperties;
import com.indivaragroup.spring.boot.enterprise.config.DatabaseProperties;
import com.indivaragroup.spring.boot.enterprise.config.MailProperties;
import com.indivaragroup.spring.boot.enterprise.config.SalesRouteProperties;
import com.indivaragroup.spring.boot.enterprise.service.FeatureService;
import com.indivaragroup.spring.boot.enterprise.service.ResourceLoaderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("dev")
class EnterpriseConfigurationTest {

    @Autowired
    private CompanyProperties companyProperties;

    @Autowired
    private DatabaseProperties databaseProperties;

    @Autowired
    private MailProperties mailProperties;

    @Autowired
    private SalesRouteProperties salesRouteProperties;

    @Autowired
    private FeatureService featureService;

    @Autowired
    private ResourceLoaderService resourceLoaderService;

    @Test
    void testCompanyPropertiesBinding() {
        assertNotNull(companyProperties);
        // Should be overridden by application-dev.yaml
        assertEquals("MUH-DEV", companyProperties.code());
        assertEquals("Multi Usaha Hebat (DEV)", companyProperties.name());
        assertEquals("Asia/Jakarta", companyProperties.timezone());
    }

    @Test
    void testDatabasePropertiesBinding() {
        assertNotNull(databaseProperties);
        assertEquals("localhost", databaseProperties.host());
        assertEquals(5432, databaseProperties.port());
        assertEquals("postgres", databaseProperties.username());
        assertEquals("password", databaseProperties.password());
    }

    @Test
    void testMailPropertiesBinding() {
        assertNotNull(mailProperties);
        assertTrue(mailProperties.enabled());
        assertEquals("smtp.gmail.com", mailProperties.host());
        assertEquals(587, mailProperties.port());
    }

    @Test
    void testMailPropertiesValidation() {
        // Validation check for when mail is enabled but missing host/port
        assertThrows(IllegalArgumentException.class, () -> new MailProperties(true, "", 587));
        assertThrows(IllegalArgumentException.class, () -> new MailProperties(true, "smtp.gmail.com", null));

        // Should not throw if mail is disabled
        assertDoesNotThrow(() -> new MailProperties(false, null, null));
    }

    @Test
    void testSalesRoutePropertiesBinding() {
        assertNotNull(salesRouteProperties);
        assertEquals(250, salesRouteProperties.maxOutletPerRoute());
    }

    @Test
    void testFeatureService() {
        assertNotNull(featureService);
        assertTrue(featureService.isAttendanceEnabled());
        assertTrue(featureService.isDirectSellingEnabled());
        assertFalse(featureService.isLoyaltyEnabled());
    }

    @Test
    void testResourceLoaderService() {
        String template = resourceLoaderService.getReportTemplate();
        assertNotNull(template);
        assertTrue(template.contains("sample report template"));
    }
}
