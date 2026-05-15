package com.mizcausevic.ibmcustomconnectorstarter.services;

import com.mizcausevic.ibmcustomconnectorstarter.data.SampleStarterData;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ConnectorOperation;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ConnectorOverview;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.DashboardSummary;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.DescriptorField;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.PackagingStep;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ReviewCheck;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.Snapshot;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.StarterAsset;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StarterService {

    public DashboardSummary summary() {
        return new DashboardSummary(
            starterAssets().size(),
            operations().size(),
            descriptorFields().size(),
            packagingSteps().size(),
            "Keep the descriptor and packaging trail readable enough that a new integrator can extend the connector without reverse-engineering the runtime."
        );
    }

    public ConnectorOverview connector() {
        return SampleStarterData.connectorOverview();
    }

    public List<ConnectorOperation> operations() {
        return SampleStarterData.operations();
    }

    public List<DescriptorField> descriptorFields() {
        return SampleStarterData.descriptorFields();
    }

    public List<PackagingStep> packagingSteps() {
        return SampleStarterData.packagingSteps();
    }

    public List<ReviewCheck> reviewChecks() {
        return SampleStarterData.reviewChecks();
    }

    public List<StarterAsset> starterAssets() {
        return SampleStarterData.starterAssets();
    }

    public Snapshot snapshot() {
        return new Snapshot(
            summary(),
            connector(),
            operations(),
            descriptorFields(),
            packagingSteps(),
            reviewChecks(),
            starterAssets()
        );
    }
}
