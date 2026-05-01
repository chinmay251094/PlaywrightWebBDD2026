package framework.data;

import framework.exceptions.DataAccessException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExcelDataReader {

    private static final Map<String, List<Map<String, String>>> SHEET_CACHE =
            new LinkedHashMap<String, List<Map<String, String>>>();

    public Map<String, String> getRowByKey(String classpathFile, String sheetName, String keyColumn, String keyValue) {
        List<Map<String, String>> rows = getSheetRows(classpathFile, sheetName);
        String normalizedKeyColumn = normalize(keyColumn);
        String normalizedKeyValue = normalize(keyValue);

        for (Map<String, String> row : rows) {
            String rowValue = row.get(normalizedKeyColumn);
            if (normalizedKeyValue.equals(normalize(rowValue))) {
                return new LinkedHashMap<String, String>(row);
            }
        }

        throw new DataAccessException(
                "Row not found for key '" + keyValue + "' in column '" + keyColumn + "' (sheet=" + sheetName + ")");
    }

    private synchronized List<Map<String, String>> getSheetRows(String classpathFile, String sheetName) {
        String cacheKey = classpathFile + "::" + sheetName;
        List<Map<String, String>> cached = SHEET_CACHE.get(cacheKey);
        if (cached != null) {
            return cached;
        }
        List<Map<String, String>> loaded = loadSheetRows(classpathFile, sheetName);
        SHEET_CACHE.put(cacheKey, loaded);
        return loaded;
    }

    private List<Map<String, String>> loadSheetRows(String classpathFile, String sheetName) {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(classpathFile);
        if (inputStream == null) {
            throw new DataAccessException("Excel file not found on classpath: " + classpathFile);
        }

        try {
            Workbook workbook = new XSSFWorkbook(inputStream);
            try {
                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) {
                    throw new DataAccessException("Sheet not found: " + sheetName + " in " + classpathFile);
                }

                Row headerRow = sheet.getRow(0);
                if (headerRow == null) {
                    throw new DataAccessException("Header row is missing in sheet: " + sheetName);
                }

                List<Map<String, String>> rows = new ArrayList<Map<String, String>>();
                DataFormatter formatter = new DataFormatter();

                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row dataRow = sheet.getRow(i);
                    if (dataRow == null) {
                        continue;
                    }
                    rows.add(buildRowMap(headerRow, dataRow, formatter));
                }
                return rows;
            } finally {
                workbook.close();
            }
        } catch (Exception e) {
            throw new DataAccessException("Unable to read excel file: " + classpathFile + ", sheet=" + sheetName, e);
        } finally {
            try {
                inputStream.close();
            } catch (Exception ignored) {
            }
        }
    }

    private Map<String, String> buildRowMap(Row headerRow, Row dataRow, DataFormatter formatter) {
        Map<String, String> rowMap = new LinkedHashMap<String, String>();
        int lastCellNum = headerRow.getLastCellNum();
        for (int cellIndex = 0; cellIndex < lastCellNum; cellIndex++) {
            Cell headerCell = headerRow.getCell(cellIndex);
            if (headerCell == null) {
                continue;
            }
            String key = normalize(formatter.formatCellValue(headerCell));
            if (key.length() == 0) {
                continue;
            }

            Cell valueCell = dataRow.getCell(cellIndex);
            String value = "";
            if (valueCell != null) {
                value = normalize(formatter.formatCellValue(valueCell));
            }
            rowMap.put(key, value);
        }
        return rowMap;
    }

    private String normalize(String input) {
        if (input == null) {
            return "";
        }
        return input.replace('\u00A0', ' ').trim();
    }
}
