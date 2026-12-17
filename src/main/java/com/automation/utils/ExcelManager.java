package com.automation.utils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class ExcelManager {

    private ExcelManager() {}

    public static Object[][] readSheet(
            Path filePath,
            String sheetName
    ) throws IOException {

        // Validate the file path
        if (filePath == null || !Files.isRegularFile(filePath)) {
            throw new FileNotFoundException(
                    "Excel file not found: " + filePath
            );
        }

        // Validate the sheet name
        if (sheetName == null || sheetName.isBlank()) {
            throw new IllegalArgumentException(
                    "Sheet name cannot be empty"
            );
        }

        // Open the workbook
        try (Workbook workbook =
                     WorkbookFactory.create(filePath.toFile())) {

            // Get the requested worksheet
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Read the header row
            int headerRowIndex = sheet.getFirstRowNum();

            Row headerRow = sheet.getRow(headerRowIndex);

            if (headerRow == null || headerRow.getLastCellNum() <= 0) {
                throw new IllegalStateException(
                        "Excel sheet has no valid header row"
                );
            }

            // Determine the number of columns
            int columnCount = headerRow.getLastCellNum();

            // Convert cell values into formatted strings
            DataFormatter formatter = new DataFormatter();

            // Store test data
            List<Object[]> data = new ArrayList<>();

            // Start after the header row
            for (int rowIndex = headerRowIndex + 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                // Skip missing rows
                if (row == null) {
                    continue;
                }

                Object[] rowData = new Object[columnCount];

                boolean hasData = false;

                // Read each column
                for (int columnIndex = 0;
                     columnIndex < columnCount;
                     columnIndex++) {

                    Cell cell = row.getCell(
                            columnIndex,
                            Row.MissingCellPolicy.RETURN_BLANK_AS_NULL
                    );

                    String cellValue = cell == null
                            ? ""
                            : formatter.formatCellValue(cell);

                    rowData[columnIndex] = cellValue;

                    if (!cellValue.isBlank()) {
                        hasData = true;
                    }
                }

                // Add only non-empty rows
                if (hasData) {
                    data.add(rowData);
                }
            }

            if (data.isEmpty()) {
                throw new IllegalStateException(
                        "No test data found in sheet: " + sheetName
                );
            }

            // Convert List<Object[]> into Object[][]
            return data.toArray(new Object[0][]);
        }
    }
}