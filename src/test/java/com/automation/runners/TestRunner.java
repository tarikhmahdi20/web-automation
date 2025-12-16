package com.automation.runners;

import org.testng.TestNG;
import java.util.Collections;
import java.io.File;

public class TestRunner {
    public static void main(String[] args) {
        TestNG testng = new TestNG();

        // Define the path to testng.xml
        String xmlFileName = "testng.xml";
        File xmlFile = new File(xmlFileName);

        if (!xmlFile.exists()) {
            System.err.println("testng.xml not found at: " + xmlFile.getAbsolutePath());
            System.exit(1);
        }

        testng.setTestSuites(Collections.singletonList(xmlFileName));
        testng.run();
    }
}
