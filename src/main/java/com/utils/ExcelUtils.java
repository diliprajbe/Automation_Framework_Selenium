package com.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    /**
     * Get data for a specific test case from Excel.
     *
     * @param excelFilePath Full path to Excel file
     * @param sheetName     Sheet name
     * @param testName      TestCaseID to match
     * @return Map of column header -> value for the matching row
     */
    public static Map<String, String> getDataForTest(String excelFilePath, String sheetName, String testName) {
        Map<String, String> rowData = new HashMap<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis = new FileInputStream(new File(excelFilePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file.");
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new RuntimeException("Header row missing in Excel sheet.");
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = headerRow.getPhysicalNumberOfCells();

            for (int i = 1; i < rowCount; i++) { // start after header
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell firstCell = row.getCell(0);
                if (firstCell == null) continue;

                String currentTestCaseId = formatter.formatCellValue(firstCell);
                if (currentTestCaseId.equalsIgnoreCase(testName)) {
                    for (int j = 1; j < colCount; j++) { // skip TestCaseID column
                        Cell cell = row.getCell(j);
                        String key = formatter.formatCellValue(headerRow.getCell(j));
                        String value = (cell != null) ? formatter.formatCellValue(cell) : "";
                        rowData.put(key, value);
                    }
                    break; // found the matching row, exit loop
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return rowData;
    }

}
