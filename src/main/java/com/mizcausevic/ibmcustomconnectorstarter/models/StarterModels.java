package com.mizcausevic.ibmcustomconnectorstarter.models;

import java.util.List;

public final class StarterModels {

    private StarterModels() {
    }

    public record DashboardSummary(
        int templateFiles,
        int operationsModeled,
        int descriptorFields,
        int packagingSteps,
        String leadRecommendation
    ) {
    }

    public record ConnectorOverview(
        String connectorName,
        String version,
        String transport,
        String authModel,
        String owner,
        String runtimeTarget,
        List<String> designGoals
    ) {
    }

    public record ConnectorOperation(
        String operationKey,
        String displayName,
        String method,
        String pathTemplate,
        String inputContract,
        String outputContract,
        String rationale
    ) {
    }

    public record DescriptorField(
        String fieldName,
        String fieldType,
        boolean required,
        String scope,
        String sampleValue,
        String rationale
    ) {
    }

    public record PackagingStep(
        String stepName,
        String outputArtifact,
        String verification,
        String detail
    ) {
    }

    public record ReviewCheck(
        String category,
        String status,
        String question,
        String recommendedAction
    ) {
    }

    public record StarterAsset(
        String assetName,
        String relativePath,
        String purpose
    ) {
    }

    public record Snapshot(
        DashboardSummary dashboard,
        ConnectorOverview connector,
        List<ConnectorOperation> operations,
        List<DescriptorField> descriptorFields,
        List<PackagingStep> packagingSteps,
        List<ReviewCheck> reviewChecks,
        List<StarterAsset> starterAssets
    ) {
    }
}
