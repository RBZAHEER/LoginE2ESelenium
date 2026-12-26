
package com.automation.utils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    public static Object[][] readExcel(String filePath, String sheetName) {

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            int rows = sheet.getPhysicalNumberOfRows();

            if (rows <= 1) {
                throw new IllegalArgumentException(
                        "No test data found in Excel"
                );
            }

            int cols = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rows - 1][cols];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i < rows; i++) {

                Row row = sheet.getRow(i);

                for (int j = 0; j < cols; j++) {

                    Cell cell = row.getCell(
                            j,
                            Row.MissingCellPolicy.CREATE_NULL_AS_BLANK
                    );

                    data[i - 1][j] =
                            formatter.formatCellValue(cell).trim();
                }
            }

            return data;

        } catch (IOException e) {
            throw new RuntimeException("Unable to read Excel file", e);
        }
    }
}
