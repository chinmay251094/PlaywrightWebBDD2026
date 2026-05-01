package framework.reporting;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.xml.XmlSuite;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CustomHtmlReportListener implements IReporter {

    @Override
    public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {
        ReportStats stats = collectTestNgStats(suites);
        CucumberStats cucumberStats = collectCucumberStats(Paths.get("target", "cucumber-json"));
        List<Path> screenshots = collectFailureScreenshots(Paths.get("target", "screenshots", "failures"));
        String html = buildHtml(stats, cucumberStats, screenshots);

        try {
            Path out = Paths.get(outputDirectory, "custom-automation-report.html");
            Files.createDirectories(out.getParent());
            Files.writeString(out, html, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate custom automation report", e);
        }
    }

    private ReportStats collectTestNgStats(List<ISuite> suites) {
        ReportStats stats = new ReportStats();
        for (ISuite suite : suites) {
            Map<String, ISuiteResult> results = suite.getResults();
            for (ISuiteResult suiteResult : results.values()) {
                ITestContext ctx = suiteResult.getTestContext();
                stats.passed += ctx.getPassedTests().size();
                stats.failed += ctx.getFailedTests().size();
                stats.skipped += ctx.getSkippedTests().size();
                addResults(stats.failedResults, ctx.getFailedTests().getAllResults(), "FAILED");
                addResults(stats.skippedResults, ctx.getSkippedTests().getAllResults(), "SKIPPED");
            }
        }
        return stats;
    }

    private void addResults(List<String> bucket, Collection<ITestResult> results, String status) {
        for (ITestResult result : results) {
            long durationMs = result.getEndMillis() - result.getStartMillis();
            String detail = status
                    + " | " + result.getTestClass().getName()
                    + "." + result.getMethod().getMethodName()
                    + " | " + durationMs + " ms";
            Throwable t = result.getThrowable();
            if (t != null && t.getMessage() != null) {
                detail = detail + " | " + firstLine(t.getMessage());
            }
            bucket.add(detail);
        }
    }

    private CucumberStats collectCucumberStats(Path jsonDir) {
        CucumberStats stats = new CucumberStats();
        if (!Files.exists(jsonDir)) {
            return stats;
        }
        ObjectMapper mapper = new ObjectMapper();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(jsonDir, "*.json")) {
            for (Path path : stream) {
                try {
                    JsonNode root = mapper.readTree(path.toFile());
                    if (!root.isArray()) {
                        continue;
                    }
                    PhaseStats perFile = new PhaseStats();
                    for (JsonNode feature : root) {
                        JsonNode elements = feature.get("elements");
                        if (elements == null || !elements.isArray()) {
                            continue;
                        }
                        for (JsonNode scenario : elements) {
                            stats.totalScenarios++;
                            perFile.total++;
                            String scenarioStatus = deriveScenarioStatus(scenario);
                            if ("failed".equalsIgnoreCase(scenarioStatus)) {
                                stats.failedScenarios++;
                                perFile.failed++;
                            } else if ("skipped".equalsIgnoreCase(scenarioStatus)) {
                                stats.skippedScenarios++;
                                perFile.skipped++;
                            } else {
                                stats.passedScenarios++;
                                perFile.passed++;
                            }
                        }
                    }
                    stats.byJsonFile.put(path.getFileName().toString(), perFile);
                } catch (Exception ignored) {
                }
            }
        } catch (IOException ignored) {
        }
        return stats;
    }

    private String deriveScenarioStatus(JsonNode scenario) {
        JsonNode steps = scenario.get("steps");
        if (steps == null || !steps.isArray()) {
            return "unknown";
        }
        boolean hasSkipped = false;
        for (JsonNode step : steps) {
            JsonNode result = step.get("result");
            if (result == null) {
                continue;
            }
            String status = value(result.get("status"));
            if ("failed".equalsIgnoreCase(status)) {
                return "failed";
            }
            if ("skipped".equalsIgnoreCase(status)) {
                hasSkipped = true;
            }
        }
        if (hasSkipped) {
            return "skipped";
        }
        return "passed";
    }

    private List<Path> collectFailureScreenshots(Path screenshotDir) {
        List<Path> files = new ArrayList<Path>();
        if (!Files.exists(screenshotDir)) {
            return files;
        }
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(screenshotDir, "*.png")) {
            for (Path path : stream) {
                files.add(path);
            }
        } catch (IOException ignored) {
        }
        return files;
    }

    private String buildHtml(ReportStats stats, CucumberStats cucumberStats, List<Path> screenshots) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><head><title>Automation Custom Report</title>")
                .append("<style>")
                .append("body{font-family:Arial,sans-serif;margin:24px;}h1,h2{color:#1f3c88;}table{border-collapse:collapse;width:100%;margin-bottom:18px;}th,td{border:1px solid #ddd;padding:8px;}th{background:#f5f7fb;}")
                .append(".ok{color:#2e7d32;font-weight:bold;}.fail{color:#c62828;font-weight:bold;}.skip{color:#ef6c00;font-weight:bold;}")
                .append("</style></head><body>");
        sb.append("<h1>Custom Automation Report</h1>");
        sb.append("<p>Generated: ")
                .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                .append("</p>");

        sb.append("<h2>TestNG Summary</h2>");
        sb.append("<table><tr><th>Passed</th><th>Failed</th><th>Skipped</th></tr>")
                .append("<tr><td class='ok'>").append(stats.passed).append("</td>")
                .append("<td class='fail'>").append(stats.failed).append("</td>")
                .append("<td class='skip'>").append(stats.skipped).append("</td></tr></table>");

        sb.append("<h2>Cucumber Scenario Summary (from JSON)</h2>");
        sb.append("<table><tr><th>Total</th><th>Passed</th><th>Failed</th><th>Skipped</th></tr>")
                .append("<tr><td>").append(cucumberStats.totalScenarios).append("</td>")
                .append("<td class='ok'>").append(cucumberStats.passedScenarios).append("</td>")
                .append("<td class='fail'>").append(cucumberStats.failedScenarios).append("</td>")
                .append("<td class='skip'>").append(cucumberStats.skippedScenarios).append("</td></tr></table>");

        if (!cucumberStats.byJsonFile.isEmpty()) {
            sb.append("<h2>Cucumber Breakdown by Phase JSON</h2>");
            sb.append("<table><tr><th>JSON File</th><th>Total</th><th>Passed</th><th>Failed</th><th>Skipped</th></tr>");
            for (Map.Entry<String, PhaseStats> entry : cucumberStats.byJsonFile.entrySet()) {
                PhaseStats phase = entry.getValue();
                sb.append("<tr><td>").append(escape(entry.getKey())).append("</td>")
                        .append("<td>").append(phase.total).append("</td>")
                        .append("<td class='ok'>").append(phase.passed).append("</td>")
                        .append("<td class='fail'>").append(phase.failed).append("</td>")
                        .append("<td class='skip'>").append(phase.skipped).append("</td></tr>");
            }
            sb.append("</table>");
        }

        appendList(sb, "Failed Tests (TestNG)", stats.failedResults);
        appendList(sb, "Skipped Tests (TestNG)", stats.skippedResults);

        sb.append("<h2>Failure Screenshots</h2>");
        if (screenshots.isEmpty()) {
            sb.append("<p>No failure screenshots found.</p>");
        } else {
            sb.append("<ul>");
            for (Path path : screenshots) {
                String href = toFileUri(path);
                sb.append("<li>")
                        .append("<a href='").append(href).append("'>")
                        .append(escape(path.getFileName().toString()))
                        .append("</a>")
                        .append(" &mdash; ")
                        .append(escape(path.toString().replace("\\", "/")))
                        .append("</li>");
            }
            sb.append("</ul>");
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    private void appendList(StringBuilder sb, String title, List<String> items) {
        sb.append("<h2>").append(title).append("</h2>");
        if (items.isEmpty()) {
            sb.append("<p>None.</p>");
            return;
        }
        sb.append("<ul>");
        for (String item : items) {
            sb.append("<li>").append(escape(item)).append("</li>");
        }
        sb.append("</ul>");
    }

    private String firstLine(String message) {
        int idx = message.indexOf('\n');
        return idx < 0 ? message : message.substring(0, idx);
    }

    private String value(JsonNode node) {
        return node == null ? "" : node.asText("");
    }

    private String escape(String raw) {
        return raw.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private String toFileUri(Path path) {
        return path.toAbsolutePath().toUri().toString();
    }

    private static class ReportStats {
        int passed;
        int failed;
        int skipped;
        final List<String> failedResults = new ArrayList<String>();
        final List<String> skippedResults = new ArrayList<String>();
    }

    private static class CucumberStats {
        int totalScenarios;
        int passedScenarios;
        int failedScenarios;
        int skippedScenarios;
        final Map<String, PhaseStats> byJsonFile = new LinkedHashMap<String, PhaseStats>();
    }

    private static class PhaseStats {
        int total;
        int passed;
        int failed;
        int skipped;
    }
}
