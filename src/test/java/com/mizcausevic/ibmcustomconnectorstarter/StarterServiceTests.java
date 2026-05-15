package com.mizcausevic.ibmcustomconnectorstarter;

import com.mizcausevic.ibmcustomconnectorstarter.services.StarterService;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StarterServiceTests {

    private final StarterService starterService = new StarterService();

    @Test
    void buildsExpectedSummary() {
        var summary = starterService.summary();

        assertThat(summary.templateFiles()).isEqualTo(5);
        assertThat(summary.operationsModeled()).isEqualTo(3);
        assertThat(summary.descriptorFields()).isEqualTo(6);
        assertThat(summary.packagingSteps()).isEqualTo(4);
    }

    @Test
    void snapshotContainsStarterAssets() {
        var snapshot = starterService.snapshot();

        assertThat(snapshot.starterAssets()).hasSize(5);
        assertThat(snapshot.connector().connectorName()).contains("Account Lookup");
    }
}
