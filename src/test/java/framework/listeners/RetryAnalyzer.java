package framework.listeners;

import framework.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Map<String, Integer> RETRY_COUNTS = new ConcurrentHashMap<String, Integer>();
    private static final String GROUPS_KEY = "test.retry.enabled.groups";
    private static final String APPLY_TO_UNGROUPED_KEY = "test.retry.apply.to.ungrouped";
    private static final int MAX_RETRY = ConfigReader.getInstance().getInt("test.retry.max");
    private static final Set<String> ENABLED_GROUPS = loadEnabledGroups();
    private static final boolean APPLY_TO_UNGROUPED =
            ConfigReader.getInstance().getBoolean(APPLY_TO_UNGROUPED_KEY);

    private int currentAttempt = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (currentAttempt < MAX_RETRY) {
            currentAttempt++;
            String key = buildKey(result);
            Integer existing = RETRY_COUNTS.get(key);
            if (existing == null) {
                existing = 0;
            }
            RETRY_COUNTS.put(key, existing + 1);
            return true;
        }
        return false;
    }

    public static Map<String, Integer> getRetrySnapshot() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(RETRY_COUNTS));
    }

    public static int getMaxRetry() {
        return MAX_RETRY;
    }

    public static Set<String> getEnabledGroups() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(ENABLED_GROUPS));
    }

    public static boolean isApplyToUngrouped() {
        return APPLY_TO_UNGROUPED;
    }

    private String buildKey(ITestResult result) {
        return result.getTestClass().getName() + "#" + result.getMethod().getMethodName();
    }

    private static Set<String> loadEnabledGroups() {
        String raw = ConfigReader.getInstance().get(GROUPS_KEY);
        Set<String> groups = new LinkedHashSet<String>();
        if (raw == null || raw.trim().length() == 0) {
            return groups;
        }

        String[] tokens = raw.split(",");
        for (String token : tokens) {
            if (token == null) {
                continue;
            }
            String normalized = token.trim().toLowerCase();
            if (normalized.length() > 0) {
                groups.add(normalized);
            }
        }
        return groups;
    }
}
