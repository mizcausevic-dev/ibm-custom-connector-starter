package com.mizcausevic.ibmcustomconnectorstarter.controllers;

import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ConnectorOperation;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.DescriptorField;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.PackagingStep;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.ReviewCheck;
import com.mizcausevic.ibmcustomconnectorstarter.models.StarterModels.StarterAsset;
import com.mizcausevic.ibmcustomconnectorstarter.services.StarterService;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PageController {

    private final StarterService starterService;

    public PageController(StarterService starterService) {
        this.starterService = starterService;
    }

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String overview() {
        var summary = starterService.summary();
        var connector = starterService.connector();
        var operations = starterService.operations();
        var checks = starterService.reviewChecks();

        String body = """
            <section class="hero">
              <div class="eyebrow">IBM App Connect starter</div>
              <h1>Custom connector starter for factory, descriptor, and packaging work.</h1>
              <p>Use this repo as the reviewable baseline for IBM App Connect custom connectors: operation contracts, descriptor fields, runtime registration, and packaging steps all in one place.</p>
              <div class="callout">
                <strong>Lead recommendation</strong>
                <span>%s</span>
              </div>
            </section>
            <section class="grid grid-four">
              %s
              %s
              %s
              %s
            </section>
            <section class="grid grid-two">
              <article class="panel section">
                <div class="eyebrow">Connector profile</div>
                <h2>%s</h2>
                <p>%s · %s · %s</p>
                %s
              </article>
              <article class="panel section">
                <div class="eyebrow">Readiness review</div>
                <h2>The starter ships with checks that keep the connector legible.</h2>
                <p>These are the review questions a platform or integration team should be able to answer before the first archive is handed over.</p>
                %s
              </article>
            </section>
            """.formatted(
            escape(summary.leadRecommendation()),
            metricCard("Template files", Integer.toString(summary.templateFiles()), "Starter assets available to copy or adapt."),
            metricCard("Operations modeled", Integer.toString(summary.operationsModeled()), "Sample read, search, and mutation patterns."),
            metricCard("Descriptor fields", Integer.toString(summary.descriptorFields()), "Connection, auth, and manifest properties."),
            metricCard("Packaging steps", Integer.toString(summary.packagingSteps()), "Build, descriptor, service loader, and archive flow."),
            escape(connector.connectorName()),
            escape(connector.runtimeTarget()),
            escape(connector.transport()),
            escape(connector.authModel()),
            signalList(connector.designGoals()),
            reviewList(checks)
        );

        return page("overview", body);
    }

    @GetMapping(value = "/connector-anatomy", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String anatomy() {
        var connector = starterService.connector();
        List<ConnectorOperation> operations = starterService.operations();

        StringBuilder rows = new StringBuilder();
        for (ConnectorOperation operation : operations) {
            rows.append("""
                <div class="list-row">
                  <div>
                    <h3>%s</h3>
                    <div class="meta mono">%s %s</div>
                    <div class="meta">%s</div>
                    <div class="signal-row"><span class="signal">%s</span><span class="signal">%s</span></div>
                  </div>
                </div>
                """.formatted(
                escape(operation.displayName()),
                escape(operation.method()),
                escape(operation.pathTemplate()),
                escape(operation.rationale()),
                escape(operation.inputContract()),
                escape(operation.outputContract())
            ));
        }

        String body = """
            <section class="hero">
              <div class="eyebrow">Connector anatomy</div>
              <h1>Operation modeling that makes the custom connector easier to extend.</h1>
              <p>%s ships as a clear starter instead of a black-box bundle: transport, auth, operations, and output contracts are all visible for review.</p>
            </section>
            <section class="grid grid-two">
              <article class="panel section">
                <div class="eyebrow">Runtime profile</div>
                <h2>%s</h2>
                <p>%s · owned by %s</p>
                %s
              </article>
              <article class="panel section">
                <div class="eyebrow">Operation lanes</div>
                <h2>The starter includes the three connector patterns teams usually need first.</h2>
                <p>Read operations, collection search, and write-safe mutation handling are all modeled before deeper customization begins.</p>
                %s
              </article>
            </section>
            """.formatted(
            escape(connector.connectorName()),
            escape(connector.version()),
            escape(connector.runtimeTarget()),
            escape(connector.owner()),
            signalList(List.of(
                "Transport: " + connector.transport(),
                "Auth: " + connector.authModel(),
                "Target: " + connector.runtimeTarget(),
                "Version: " + connector.version()
            )),
            rows.toString()
        );

        return page("anatomy", body);
    }

    @GetMapping(value = "/descriptor", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String descriptor() {
        var fields = starterService.descriptorFields();
        var assets = starterService.starterAssets();

        StringBuilder tableRows = new StringBuilder();
        for (DescriptorField field : fields) {
            tableRows.append("""
                <tr>
                  <td><strong>%s</strong><div class="meta mono">%s</div></td>
                  <td>%s</td>
                  <td>%s</td>
                  <td>%s</td>
                  <td>%s</td>
                </tr>
                """.formatted(
                escape(field.fieldName()),
                escape(field.fieldType()),
                field.required() ? "Required" : "Optional",
                escape(field.scope()),
                escape(field.sampleValue()),
                escape(field.rationale())
            ));
        }

        StringBuilder assetRows = new StringBuilder();
        for (StarterAsset asset : assets) {
            assetRows.append("""
                <div class="list-row">
                  <div>
                    <h3>%s</h3>
                    <div class="meta mono">%s</div>
                    <div class="meta">%s</div>
                  </div>
                </div>
                """.formatted(escape(asset.assetName()), escape(asset.relativePath()), escape(asset.purpose())));
        }

        String body = """
            <section class="hero">
              <div class="eyebrow">Descriptor surface</div>
              <h1>Descriptor fields and starter assets stay reviewable before packaging.</h1>
              <p>The point of the starter is not only to compile. It is to keep connection fields, credential boundaries, and operation metadata easy to inspect before the archive is assembled.</p>
            </section>
            <section class="grid grid-two">
              <article class="panel table-panel">
                <table>
                  <thead>
                    <tr><th>Field</th><th>Required</th><th>Scope</th><th>Sample</th><th>Why it exists</th></tr>
                  </thead>
                  <tbody>%s</tbody>
                </table>
              </article>
              <article class="panel section">
                <div class="eyebrow">Starter assets</div>
                <h2>The repo includes the files teams usually hunt down piecemeal.</h2>
                <p>Descriptor JSON, Java factory code, service registration, and packaging layout are already broken out into starter assets.</p>
                %s
              </article>
            </section>
            """.formatted(tableRows, assetRows);

        return page("descriptor", body);
    }

    @GetMapping(value = "/packaging", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String packaging() {
        var steps = starterService.packagingSteps();
        var checks = starterService.reviewChecks();

        StringBuilder stepRows = new StringBuilder();
        int stepNumber = 1;
        for (PackagingStep step : steps) {
            stepRows.append("""
                <div class="timeline-row">
                  <div class="timeline-step">%s</div>
                  <div class="timeline-body">
                    <h3>%s</h3>
                    <div class="meta mono">%s</div>
                    <div class="meta">%s</div>
                    <div class="signal-row"><span class="signal">%s</span></div>
                  </div>
                </div>
                """.formatted(
                Integer.toString(stepNumber++),
                escape(step.stepName()),
                escape(step.outputArtifact()),
                escape(step.detail()),
                escape(step.verification())
            ));
        }

        String body = """
            <section class="hero">
              <div class="eyebrow">Packaging flow</div>
              <h1>Bundle the connector with a trail another engineer can actually follow.</h1>
              <p>The archive matters, but the bigger signal is whether the descriptor, provider hook, and build steps are documented clearly enough for a handoff.</p>
            </section>
            <section class="grid grid-two">
              <article class="panel section">
                <div class="eyebrow">Build and archive sequence</div>
                <h2>The starter turns packaging into a repeatable checklist.</h2>
                <p>Compile, describe, register, and bundle. Each step produces an artifact and a verification touchpoint.</p>
                %s
              </article>
              <article class="panel section">
                <div class="eyebrow">Review gates</div>
                <h2>Packaging is safer when descriptor and secret handling are visible.</h2>
                <p>These review checks keep the starter from drifting into magic-file territory.</p>
                %s
              </article>
            </section>
            """.formatted(stepRows, reviewList(checks));

        return page("packaging", body);
    }

    @GetMapping(value = "/verification", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String verification() {
        var summary = starterService.summary();
        var checks = starterService.reviewChecks();

        long readyCount = checks.stream().filter(check -> "ready".equals(check.status())).count();
        long reviewCount = checks.stream().filter(check -> "review".equals(check.status())).count();

        String body = """
            <section class="hero">
              <div class="eyebrow">Verification</div>
              <h1>What the starter proves before a connector ever reaches App Connect packaging.</h1>
              <p>The current snapshot shows how much of the starter is modeled, how many checks are in the ready lane, and where the descriptor or packaging story still needs attention.</p>
            </section>
            <section class="grid grid-four">
              %s
              %s
              %s
              %s
            </section>
            <section class="grid grid-two">
              <article class="panel section">
                <div class="eyebrow">Ready checks</div>
                <h2>The starter already demonstrates the connector basics clearly.</h2>
                <p>Operation contracts and descriptor hygiene are in the ready lane, so new contributors can understand the shape quickly.</p>
                <div class="signal-row"><span class="signal">%d ready</span><span class="signal">%d review</span></div>
              </article>
              <article class="panel section">
                <div class="eyebrow">Review lane</div>
                <h2>The remaining work is about discipline, not missing structure.</h2>
                <p>Credential treatment and packaging legibility still deserve explicit review before the starter becomes the team baseline.</p>
                %s
              </article>
            </section>
            """.formatted(
            metricCard("Starter assets", Integer.toString(summary.templateFiles()), "Real files in the repo for descriptor, Java, service hooks, and assembly."),
            metricCard("Modeled operations", Integer.toString(summary.operationsModeled()), "Read, search, and mutation patterns already represented."),
            metricCard("Ready checks", Long.toString(readyCount), "Review gates already in the green lane."),
            metricCard("Review checks", Long.toString(reviewCount), "Areas still worth human inspection before wide reuse."),
            readyCount,
            reviewCount,
            reviewList(checks.stream().filter(check -> "review".equals(check.status())).toList())
        );

        return page("verification", body);
    }

    @GetMapping(value = "/docs", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String docs() {
        String body = """
            <section class="hero">
              <div class="eyebrow">Docs</div>
              <h1>Route and payload map for the IBM custom connector starter.</h1>
              <p>The HTML routes explain the starter visually. The JSON routes expose the same summary, descriptor, packaging, and review payloads for tests and automation.</p>
            </section>
            <section class="grid grid-two">
              <article class="panel section">
                <div class="eyebrow">HTML surfaces</div>
                <h2>The repo keeps the starter legible from several angles.</h2>
                <div class="list-row"><div><h3>Overview</h3><div class="meta mono">GET /</div></div></div>
                <div class="list-row"><div><h3>Connector anatomy</h3><div class="meta mono">GET /connector-anatomy</div></div></div>
                <div class="list-row"><div><h3>Descriptor</h3><div class="meta mono">GET /descriptor</div></div></div>
                <div class="list-row"><div><h3>Packaging</h3><div class="meta mono">GET /packaging</div></div></div>
                <div class="list-row"><div><h3>Verification</h3><div class="meta mono">GET /verification</div></div></div>
              </article>
              <article class="panel section">
                <div class="eyebrow">JSON APIs</div>
                <h2>The same starter state is available as machine-readable payloads.</h2>
                <div class="list-row"><div><h3>Summary</h3><div class="meta mono">GET /api/dashboard/summary</div></div></div>
                <div class="list-row"><div><h3>Connector + operations</h3><div class="meta mono">GET /api/connector · GET /api/operations</div></div></div>
                <div class="list-row"><div><h3>Descriptor + packaging</h3><div class="meta mono">GET /api/descriptor · GET /api/packaging</div></div></div>
                <div class="list-row"><div><h3>Review + assets</h3><div class="meta mono">GET /api/review · GET /api/assets</div></div></div>
                <div class="list-row"><div><h3>Composite snapshot</h3><div class="meta mono">GET /api/sample</div></div></div>
              </article>
            </section>
            """;

        return page("docs", body);
    }

    private String page(String active, String body) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
              <meta charset="utf-8" />
              <meta name="viewport" content="width=device-width, initial-scale=1" />
              <title>IBM Custom Connector Starter</title>
              <style>
                :root {
                  color-scheme: dark;
                  --bg: #0f1728;
                  --panel: #161616;
                  --panel-soft: #1d2535;
                  --line: rgba(255,255,255,0.08);
                  --text: #f4f4f4;
                  --muted: #c6c6c6;
                  --ibm-blue: #0f62fe;
                  --ibm-blue-2: #4589ff;
                  --ibm-teal: #08bdba;
                  --ibm-green: #42be65;
                  --ibm-amber: #f1c21b;
                }
                * { box-sizing: border-box; }
                body {
                  margin: 0;
                  font-family: Inter, "Segoe UI", system-ui, sans-serif;
                  color: var(--text);
                  background:
                    radial-gradient(circle at top right, rgba(15,98,254,0.18), transparent 24%%),
                    radial-gradient(circle at top left, rgba(8,189,186,0.10), transparent 18%%),
                    linear-gradient(180deg, #0b1220 0%%, #0f1728 100%%);
                }
                a { color: inherit; text-decoration: none; }
                .shell { max-width: 1450px; margin: 0 auto; padding: 28px; }
                .topbar {
                  display: flex; align-items: center; justify-content: space-between; gap: 18px;
                  padding: 20px 24px; border-radius: 24px; border: 1px solid var(--line);
                  background: linear-gradient(180deg, rgba(22,22,22,0.96), rgba(15,23,40,0.94));
                  box-shadow: 0 26px 54px rgba(0,0,0,0.26);
                }
                .brand { display: flex; align-items: center; gap: 14px; }
                .mark {
                  width: 48px; height: 48px; border-radius: 14px; display: grid; place-items: center;
                  background: linear-gradient(135deg, var(--ibm-blue), var(--ibm-blue-2));
                  color: #fff; font-weight: 900; letter-spacing: 0.04em;
                }
                .brand strong { display: block; font-size: 18px; }
                .brand span { display: block; margin-top: 4px; color: #8fdcff; font-size: 11px; letter-spacing: 0.18em; text-transform: uppercase; }
                .nav { display: flex; flex-wrap: wrap; gap: 10px; }
                .nav-link {
                  padding: 12px 16px; border-radius: 999px; border: 1px solid var(--line);
                  background: rgba(255,255,255,0.03); color: #c6d0e0; font-size: 11px; font-weight: 800; letter-spacing: 0.14em; text-transform: uppercase;
                }
                .nav-link.active { background: linear-gradient(135deg, var(--ibm-blue), var(--ibm-blue-2)); color: white; }
                .hero, .panel {
                  border: 1px solid var(--line);
                  background: linear-gradient(180deg, rgba(20,26,40,0.95), rgba(16,22,35,0.95));
                  box-shadow: 0 22px 54px rgba(0,0,0,0.18);
                }
                .hero {
                  margin-top: 20px; padding: 28px; border-radius: 28px;
                }
                .eyebrow {
                  color: #8fdcff; font-size: 11px; font-weight: 800; letter-spacing: 0.22em; text-transform: uppercase;
                }
                h1 {
                  margin: 14px 0 12px; font-size: clamp(40px, 5vw, 70px); line-height: 0.95; letter-spacing: -0.05em;
                  font-family: Georgia, "Times New Roman", serif;
                }
                h2 {
                  margin: 12px 0 8px; font-size: 28px; line-height: 1.1; letter-spacing: -0.03em; font-family: Georgia, "Times New Roman", serif;
                }
                h3 { margin: 0; font-size: 22px; letter-spacing: -0.02em; }
                p, .meta { color: var(--muted); line-height: 1.6; }
                p, h1, h2, h3, td, th, span, strong, div { overflow-wrap: anywhere; }
                .callout {
                  margin-top: 20px; padding: 18px 20px; border-radius: 18px; background: rgba(255,255,255,0.04); border: 1px solid var(--line);
                }
                .callout strong {
                  display: block; color: var(--ibm-amber); margin-bottom: 8px; font-size: 10px; letter-spacing: 0.18em; text-transform: uppercase;
                }
                .grid { display: grid; gap: 18px; margin-top: 20px; }
                .grid-four { grid-template-columns: repeat(4, minmax(0, 1fr)); }
                .grid-two { grid-template-columns: 1fr 1fr; }
                .section { padding: 24px; border-radius: 26px; }
                .table-panel { overflow: hidden; border-radius: 26px; }
                .metric { padding: 22px; border-radius: 24px; }
                .metric .label { color: #8ea4c2; font-size: 10px; font-weight: 800; letter-spacing: 0.18em; text-transform: uppercase; }
                .metric .value { margin-top: 12px; font-size: 44px; font-weight: 900; letter-spacing: -0.04em; }
                .list-row, .timeline-row {
                  padding: 18px 0; border-top: 1px solid rgba(255,255,255,0.06);
                  display: grid; gap: 12px;
                }
                .list-row:first-of-type, .timeline-row:first-of-type { border-top: none; }
                .signal-row { display: flex; flex-wrap: wrap; gap: 10px; margin-top: 12px; }
                .signal {
                  display: inline-flex; align-items: center; padding: 8px 10px; border-radius: 999px;
                  background: rgba(15,98,254,0.12); color: #a6c8ff; font-size: 10px; font-weight: 800; letter-spacing: 0.12em; text-transform: uppercase;
                }
                .status {
                  display: inline-flex; align-items: center; justify-content: center; min-width: 92px;
                  padding: 8px 12px; border-radius: 999px; font-size: 10px; font-weight: 900; letter-spacing: 0.14em; text-transform: uppercase;
                }
                .status.ready { color: #9ef0a3; background: rgba(66,190,101,0.12); border: 1px solid rgba(66,190,101,0.18); }
                .status.review { color: #f1c21b; background: rgba(241,194,27,0.12); border: 1px solid rgba(241,194,27,0.18); }
                .mono { font-family: "Cascadia Code", Consolas, monospace; }
                .timeline-row { grid-template-columns: 72px 1fr; }
                .timeline-step {
                  width: 56px; height: 56px; border-radius: 18px; display: grid; place-items: center;
                  background: linear-gradient(135deg, var(--ibm-blue), var(--ibm-blue-2)); color: white; font-weight: 900; font-size: 20px;
                }
                table { width: 100%%; border-collapse: collapse; }
                th, td { padding: 16px 18px; text-align: left; vertical-align: top; }
                thead th { color: #8ea4c2; font-size: 10px; text-transform: uppercase; letter-spacing: 0.16em; border-bottom: 1px solid rgba(255,255,255,0.08); }
                tbody tr + tr td { border-top: 1px solid rgba(255,255,255,0.06); }
                .footer {
                  margin-top: 18px; color: #9eb0ca; font-size: 12px; display: flex; justify-content: space-between; gap: 12px;
                }
                @media (max-width: 1180px) { .grid-four, .grid-two { grid-template-columns: 1fr 1fr; } }
                @media (max-width: 860px) { .grid-four, .grid-two { grid-template-columns: 1fr; } .topbar { display: block; } }
              </style>
            </head>
            <body>
              <main class="shell">
                <section class="topbar">
                  <div class="brand">
                    <div class="mark">IBM</div>
                    <div>
                      <strong>IBM Custom Connector Starter</strong>
                      <span>App Connect starter template + packaging guide</span>
                    </div>
                  </div>
                  <div class="nav">
                    %s
                  </div>
                </section>
                %s
                <div class="footer">
                  <span>IBM App Connect-inspired starter for descriptor, packaging, and runtime review.</span>
                  <span>Use the repo as the baseline before connector customization drifts into one-off implementation work.</span>
                </div>
              </main>
            </body>
            </html>
            """.formatted(nav(active), body);
    }

    private String nav(String active) {
        return """
            <a class="nav-link %s" href="/">Overview</a>
            <a class="nav-link %s" href="/connector-anatomy">Connector Anatomy</a>
            <a class="nav-link %s" href="/descriptor">Descriptor</a>
            <a class="nav-link %s" href="/packaging">Packaging</a>
            <a class="nav-link %s" href="/verification">Verification</a>
            <a class="nav-link %s" href="/docs">Docs</a>
            """.formatted(
            active.equals("overview") ? "active" : "",
            active.equals("anatomy") ? "active" : "",
            active.equals("descriptor") ? "active" : "",
            active.equals("packaging") ? "active" : "",
            active.equals("verification") ? "active" : "",
            active.equals("docs") ? "active" : ""
        );
    }

    private String metricCard(String label, String value, String detail) {
        return """
            <article class="panel metric">
              <div class="label">%s</div>
              <div class="value">%s</div>
              <p>%s</p>
            </article>
            """.formatted(escape(label), escape(value), escape(detail));
    }

    private String signalList(List<String> values) {
        StringBuilder builder = new StringBuilder("<div class=\"signal-row\">");
        for (String value : values) {
            builder.append("<span class=\"signal\">").append(escape(value)).append("</span>");
        }
        builder.append("</div>");
        return builder.toString();
    }

    private String reviewList(List<ReviewCheck> checks) {
        StringBuilder builder = new StringBuilder();
        for (ReviewCheck check : checks) {
            builder.append("""
                <div class="list-row">
                  <div>
                    <h3>%s</h3>
                    <div class="meta">%s</div>
                    <div class="signal-row"><span class="signal">%s</span></div>
                  </div>
                  <div><span class="status %s">%s</span></div>
                </div>
                """.formatted(
                escape(check.category()),
                escape(check.question()),
                escape(check.recommendedAction()),
                escape(check.status()),
                escape(check.status())
            ));
        }
        return builder.toString();
    }

    private String escape(String value) {
        return value
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;");
    }
}
