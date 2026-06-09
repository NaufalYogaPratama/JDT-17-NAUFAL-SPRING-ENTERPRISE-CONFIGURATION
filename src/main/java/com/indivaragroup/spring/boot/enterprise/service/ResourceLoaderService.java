package com.indivaragroup.spring.boot.enterprise.service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class ResourceLoaderService {
    private final ResourceLoader resourceLoader;
    public String getReportTemplate() {
        Resource resource = resourceLoader.getResource("classpath:/templates/report-template.txt");
        try {
            return new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read report-template.txt", e);
        }
    }
}
