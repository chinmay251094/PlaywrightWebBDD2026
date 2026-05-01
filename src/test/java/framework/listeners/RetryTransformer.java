package framework.listeners;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Set;

public class RetryTransformer implements IAnnotationTransformer {

    private static final Set<String> ENABLED_GROUPS = RetryAnalyzer.getEnabledGroups();
    private static final boolean APPLY_TO_UNGROUPED = RetryAnalyzer.isApplyToUngrouped();

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        if (annotation.getRetryAnalyzerClass() == null && shouldAttachRetry(annotation)) {
            annotation.setRetryAnalyzer(RetryAnalyzer.class);
        }
    }

    private boolean shouldAttachRetry(ITestAnnotation annotation) {
        String[] testGroups = annotation.getGroups();
        if (testGroups == null || testGroups.length == 0) {
            return APPLY_TO_UNGROUPED;
        }

        for (String testGroup : testGroups) {
            if (testGroup == null) {
                continue;
            }
            String normalized = testGroup.trim().toLowerCase();
            if (normalized.isEmpty()) {
                continue;
            }
            if (ENABLED_GROUPS.contains(normalized)) {
                return true;
            }
        }
        return false;
    }
}
