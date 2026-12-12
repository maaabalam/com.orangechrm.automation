package com.orangehrm.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public final class ExcelTestDataReader {
	private static final String TEST_CASE_COLUMN = "TestCaseName";

	private ExcelTestDataReader() {
	}

	public static Map<String, String> getTestDataForTestCase(
			String testCaseName, String workbookPath, String sheetName) throws IOException {
		if (testCaseName == null || testCaseName.isBlank()) {
			throw new IllegalArgumentException("Test case name must not be blank");
		}
		if (workbookPath == null || workbookPath.isBlank()) {
			throw new IllegalArgumentException("Workbook path must not be blank");
		}
		if (sheetName == null || sheetName.isBlank()) {
			throw new IllegalArgumentException("Worksheet name must not be blank");
		}

		File workbookFile = new File(workbookPath);
		if (!workbookFile.isFile()) {
			throw new IOException("Test data workbook not found: " + workbookFile.getAbsolutePath());
		}

		try (InputStream input = new FileInputStream(workbookFile);
				Workbook workbook = WorkbookFactory.create(input)) {
			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				throw new IOException("Worksheet '" + sheetName + "' not found in "
						+ workbookFile.getAbsolutePath());
			}

			Row headerRow = sheet.getRow(sheet.getFirstRowNum());
			if (headerRow == null) {
				throw new IOException("Worksheet '" + sheetName + "' has no header row");
			}

			DataFormatter formatter = new DataFormatter();
			if (!TEST_CASE_COLUMN.equals(formatter.formatCellValue(headerRow.getCell(0)).trim())) {
				throw new IOException("The first Excel column must be named '" + TEST_CASE_COLUMN + "'");
			}

			Map<String, Integer> columnIndexes = new LinkedHashMap<>();
			for (int columnIndex = 0; columnIndex < headerRow.getLastCellNum(); columnIndex++) {
				String header = formatter.formatCellValue(headerRow.getCell(columnIndex)).trim();
				if (header.isEmpty()) {
					continue;
				}
				if (columnIndexes.put(header, columnIndex) != null) {
					throw new IOException("Duplicate Excel column header: " + header);
				}
			}

			Map<String, String> matchingData = null;
			for (int rowIndex = sheet.getFirstRowNum() + 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
				Row row = sheet.getRow(rowIndex);
				if (row == null || !testCaseName.equals(formatter.formatCellValue(row.getCell(0)).trim())) {
					continue;
				}
				if (matchingData != null) {
					throw new IOException("More than one Excel row found for test case '"
							+ testCaseName + "'");
				}

				matchingData = new LinkedHashMap<>();
				for (Map.Entry<String, Integer> column : columnIndexes.entrySet()) {
					matchingData.put(column.getKey(),
							formatter.formatCellValue(row.getCell(column.getValue())).trim());
				}
			}

			if (matchingData == null) {
				throw new IOException("No Excel data found for test case '" + testCaseName + "'");
			}
			return matchingData;
		}
	}

	public static String getRequiredValue(
			Map<String, String> testData, String columnName, String testCaseName) throws IOException {
		if (testData == null) {
			throw new IOException("No Excel data found for test case '" + testCaseName + "'");
		}
		if (columnName == null || columnName.isBlank()) {
			throw new IllegalArgumentException("Excel column name must not be blank");
		}

		String value = testData.get(columnName);
		if (value == null || value.isBlank()) {
			throw new IOException("Missing value for Excel column '" + columnName
					+ "' for test case '" + testCaseName + "'");
		}
		return value;
	}
}
