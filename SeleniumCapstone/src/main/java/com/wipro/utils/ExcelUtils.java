package com.wipro.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.util.*;

public class ExcelUtils {

    private static Workbook workbook;
    private static Sheet sheet;

    public static void loadExcel(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(new File(filePath));
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
    }

    public static int getRowCount() {
        return sheet.getLastRowNum();
    }

    public static String getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        if (row == null) return "";
        Cell cell = row.getCell(colNum);
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell).trim();
    }

    // Returns 2D array for TestNG @DataProvider
    public static Object[][] getTestData(String filePath, String sheetName) throws IOException {
        loadExcel(filePath, sheetName);
        int rows = getRowCount();           // excludes header
        int cols = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rows][cols];
        for (int r = 1; r <= rows; r++) {
            for (int c = 0; c < cols; c++) {
                data[r - 1][c] = getCellData(r, c);
            }
        }
        return data;
    }

    public static void closeExcel() throws IOException {
        if (workbook != null) workbook.close();
    }
}