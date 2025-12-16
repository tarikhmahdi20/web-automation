package com.automation.tests;

import com.automation.utils.ConfigReader;
import com.automation.utils.ExcelUtils;
import org.testng.annotations.Test;

public class SetupData {

    @Test
    public void generateData() {
        String path = ConfigReader.getProperty("testdata.path", "TestData/LoginData.xlsx");
        ExcelUtils.createSampleData(path, "LoginData");
        System.out.println("Test Data generated at: " + path);
    }
}
