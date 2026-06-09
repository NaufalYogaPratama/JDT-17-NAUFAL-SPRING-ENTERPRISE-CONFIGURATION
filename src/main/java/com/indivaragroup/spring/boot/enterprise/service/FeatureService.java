package com.indivaragroup.spring.boot.enterprise.service;

import com.indivaragroup.spring.boot.enterprise.config.FeatureProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeatureService {
    private final FeatureProperties featureProperties;

    public boolean isAttendanceEnabled() {
        return featureProperties.attendance();
    }

    public boolean isDirectSellingEnabled() {
        return featureProperties.directSelling();
    }

    public boolean isLoyaltyEnabled() {
        return featureProperties.loyalty();
    }
}
