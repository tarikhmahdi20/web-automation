package com.automation.utils;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.File;

public class ExcelDebug {
    public static void main(String[] args) {
        String filePath = "TestData/testdata.xlsx";
        File file = new File(filePath);

        System.out.println("Checking file: " + file.getAbsolutePath());
        if (!file.exists()) {
            System.out.println("File does not exist!");
            return;
        }

        try (FileInputStream fis = new FileInputStream(file);
                Workbook workbook = new XSSFWorkbook(fis)) {

            System.out.println("Number of Sheets: " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                System.out.println("Sheet " + i + ": " + workbook.getSheetName(i));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
