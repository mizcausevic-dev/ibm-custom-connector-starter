package com.mizcausevic.ibmcustomconnectorstarter.data;

import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ConnectorOperation;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ConnectorOverview;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.DescriptorField;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.PackagingStep;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ReviewCheck;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.StarterAsset;
import java.util.List;

public final class SampleStarterData {

    private SampleStarterData() {
    }

    public static ConnectorOverview connectorOverview() {
        return new ConnectorOverview(
            "IBM App Connect Account Lookup Starter",
            "0.1.0",
            "HTTPS / JSON",
            "OAuth 2.0 client credentials",
            "Integration Engineering",
            "IBM App Connect Enterprise",
            List.of(
                "Keep the connector descriptor human-reviewable before packaging.",
                "Model operations with explicit request and response contracts.",
                "Ship a layout that makes extension and test-harness work straightforward."
            )
        );
    }

    public static List<ConnectorOperation> operations() {
        return List.of(
            new ConnectorOperation(
                "lookupAccount",
                "Lookup Account",
                "GET",
                "/v1/accounts/{accountId}",
                "accountId, includeHierarchy",
                "AccountSummary",
                "Fastest path for proving end-to-end descriptor wiring and paging posture."
            ),
            new ConnectorOperation(
                "searchAccounts",
                "Search Accounts",
                "GET",
                "/v1/accounts",
                "name, region, pageToken",
                "AccountSearchPage",
                "Shows collection-style parameter binding and response pagination."
            ),
            new ConnectorOperation(
                "upsertAccountNote",
                "Upsert Account Note",
                "POST",
                "/v1/accounts/{accountId}/notes",
                "accountId, noteBody, visibility",
                "MutationReceipt",
                "Demonstrates write-safe payload modeling and validation."
            )
        );
    }

    public static List<DescriptorField> descriptorFields() {
        return List.of(
            new DescriptorField("connectorId", "string", true, "manifest", "account-lookup-starter", "Stable identifier used by App Connect packaging and registration."),
            new DescriptorField("displayName", "string", true, "manifest", "Account Lookup Starter", "Operator-facing label in the catalog and designer."),
            new DescriptorField("baseUrl", "string", true, "connection", "https://api.example.com", "Connection-scoped endpoint root for all operations."),
            new DescriptorField("clientId", "string", true, "credential", "ibm-appconnect-starter", "OAuth client credential needed for outbound token exchange."),
            new DescriptorField("clientSecret", "password", true, "credential", "******", "Secret field intentionally isolated from descriptor export samples."),
            new DescriptorField("region", "string", false, "connection", "us-south", "Optional routing and residency hint for regional tenants.")
        );
    }

    public static List<PackagingStep> packagingSteps() {
        return List.of(
            new PackagingStep("Compile connector sources", "starter JAR", "mvn test package", "Build the connector module and ensure example operations compile cleanly."),
            new PackagingStep("Assemble descriptor", "connector-descriptor.json", "descriptor lint", "Verify manifest fields, icons, auth blocks, and operation metadata."),
            new PackagingStep("Register service entry", "META-INF/services file", "classpath scan", "Expose the connector provider to the App Connect runtime."),
            new PackagingStep("Bundle archive", "zip / bar-ready package", "smoke install", "Prepare the deployable starter package for sandbox import and visual review.")
        );
    }

    public static List<ReviewCheck> reviewChecks() {
        return List.of(
            new ReviewCheck("Descriptor hygiene", "ready", "Can a reviewer understand the connector shape without reading implementation code?", "Keep operation names, auth fields, and example payloads concise and explicit."),
            new ReviewCheck("Secret handling", "review", "Are credentials isolated from starter exports and screenshots?", "Route password-like properties through credential placeholders only."),
            new ReviewCheck("Operation contracts", "ready", "Do request and response models make paging, retries, and error cases obvious?", "Keep collection and mutation models separate to preserve clarity."),
            new ReviewCheck("Packaging trail", "review", "Could a new engineer rebuild and repackage this connector without tribal knowledge?", "Document wrapper commands, archive structure, and required runtime hooks.")
        );
    }

    public static List<StarterAsset> starterAssets() {
        return List.of(
            new StarterAsset("Connector descriptor", "starter/connector-template/descriptor/connector-descriptor.json", "Manifest fields for connector identity, auth, and modeled operations."),
            new StarterAsset("Factory class", "starter/connector-template/java/src/main/java/com/example/appconnect/connector/AccountLookupConnectorFactory.java", "Sample Java factory that wires the descriptor and operation handlers."),
            new StarterAsset("Operation handler", "starter/connector-template/java/src/main/java/com/example/appconnect/connector/LookupAccountOperation.java", "Illustrative operation implementation for request binding and response mapping."),
            new StarterAsset("Service registration", "starter/connector-template/java/src/main/resources/META-INF/services/com.ibm.appconnect.sdk.spi.ConnectorProvider", "Runtime service-loader hook for connector discovery."),
            new StarterAsset("Assembly descriptor", "starter/connector-template/assembly/assembly-descriptor.xml", "Packaging layout used to bundle sources, descriptor, and runtime metadata.")
        );
    }
}
