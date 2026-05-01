package learning.phase7.context;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Holds excel-driven row data for the current scenario.
 */
public class DataDrivenContext {

    private Map<String, String> currentRow = new LinkedHashMap<String, String>();
    private boolean shouldExecuteCurrentRow = true;

    public void setCurrentRow(Map<String, String> row) {
        currentRow = new LinkedHashMap<String, String>(row);
    }

    public String getValue(String key) {
        return currentRow.get(key);
    }

    public boolean shouldExecuteCurrentRow() {
        return shouldExecuteCurrentRow;
    }

    public void setShouldExecuteCurrentRow(boolean shouldExecuteCurrentRow) {
        this.shouldExecuteCurrentRow = shouldExecuteCurrentRow;
    }

    public Map<String, String> getAllValues() {
        return Collections.unmodifiableMap(currentRow);
    }

    public void clear() {
        currentRow.clear();
        shouldExecuteCurrentRow = true;
    }
}

