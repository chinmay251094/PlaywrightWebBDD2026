package framework.listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ExecutionAuditListener implements ITestListener, ISuiteListener {

    private LocalDateTime suiteStartTime;

    @Override
    public void onStart(ISuite suite) {
        suiteStartTime = LocalDateTime.now();
    }

    @Override
    public void onFinish(ISuite suite) {
        StringBuilder sb = new StringBuilder();
        sb.append("Phase 9 Execution Audit").append(System.lineSeparator());
        sb.append("Suite: ").append(suite.getName()).append(System.lineSeparator());
        sb.append("Started: ").append(suiteStartTime).append(System.lineSeparator());
        sb.append("Finished: ").append(LocalDateTime.now()).append(System.lineSeparator());
        sb.append(System.lineSeparator());
        sb.append("Retry Policy").append(System.lineSeparator());
        sb.append("Max retry: ").append(RetryAnalyzer.getMaxRetry()).append(System.lineSeparator());
        sb.append("Enabled groups: ").append(joinGroups(RetryAnalyzer.getEnabledGroups())).append(System.lineSeparator());
        sb.append("Apply to ungrouped tests: ").append(RetryAnalyzer.isApplyToUngrouped()).append(System.lineSeparator());
        sb.append(System.lineSeparator());

        Collection<ITestContext> contexts = new ArrayList<ITestContext>();
        for (ISuiteResult result : suite.getResults().values()) {
            contexts.add(result.getTestContext());
        }
        int passed = 0;
        int failed = 0;
        int skipped = 0;

        for (ITestContext context : contexts) {
            passed += context.getPassedTests().size();
            failed += context.getFailedTests().size();
            skipped += context.getSkippedTests().size();
        }

        sb.append("Totals").append(System.lineSeparator());
        sb.append("Passed: ").append(passed).append(System.lineSeparator());
        sb.append("Failed: ").append(failed).append(System.lineSeparator());
        sb.append("Skipped: ").append(skipped).append(System.lineSeparator());
        sb.append(System.lineSeparator());

        sb.append("Failed Tests").append(System.lineSeparator());
        List<String> failedCases = collectTestsByStatus(contexts, "FAILED");
        appendListOrNone(sb, failedCases);
        sb.append(System.lineSeparator());

        sb.append("Skipped Tests").append(System.lineSeparator());
        List<String> skippedCases = collectTestsByStatus(contexts, "SKIPPED");
        appendListOrNone(sb, skippedCases);
        sb.append(System.lineSeparator());

        sb.append("Retry Usage").append(System.lineSeparator());
        Map<String, Integer> retryMap = RetryAnalyzer.getRetrySnapshot();
        if (retryMap.isEmpty()) {
            sb.append("- none").append(System.lineSeparator());
        } else {
            for (Map.Entry<String, Integer> entry : retryMap.entrySet()) {
                sb.append("- ").append(entry.getKey()).append(" retried ").append(entry.getValue()).append(" time(s)")
                        .append(System.lineSeparator());
            }
        }

        writeAudit(sb.toString());
    }

    private List<String> collectTestsByStatus(Collection<ITestContext> contexts, String status) {
        List<String> rows = new ArrayList<String>();
        for (ITestContext context : contexts) {
            Set<ITestResult> results;
            if ("FAILED".equals(status)) {
                results = context.getFailedTests().getAllResults();
            } else {
                results = context.getSkippedTests().getAllResults();
            }
            for (ITestResult result : results) {
                String testName = result.getTestClass().getName() + "#" + result.getMethod().getMethodName();
                String details = "- " + testName + " | " + status;
                Throwable throwable = result.getThrowable();
                if (throwable != null && throwable.getMessage() != null) {
                    details = details + " | " + firstLine(throwable.getMessage());
                }
                rows.add(details);
            }
        }
        return rows;
    }

    private void appendListOrNone(StringBuilder sb, List<String> rows) {
        if (rows.isEmpty()) {
            sb.append("- none").append(System.lineSeparator());
            return;
        }
        for (String row : rows) {
            sb.append(row).append(System.lineSeparator());
        }
    }

    private String firstLine(String value) {
        int idx = value.indexOf('\n');
        if (idx < 0) {
            return value;
        }
        return value.substring(0, idx);
    }

    private void writeAudit(String content) {
        Path output = Paths.get("target", "surefire-reports", "phase9-execution-audit.txt");
        try {
            Path parent = output.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(output, content, StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    private String joinGroups(Set<String> groups) {
        if (groups == null || groups.isEmpty()) {
            return "none";
        }
        StringBuilder sb = new StringBuilder();
        for (String group : groups) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(group);
        }
        return sb.toString();
    }
}
