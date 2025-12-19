package com.example.base;

import org.openqa.selenium.*;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import java.io.File;
import java.nio.file.Files;

public class BaseTest {
protected WebDriver driver;

@AfterMethod
public void captureFailure(ITestResult result) {
if (ITestResult.FAILURE == result.getStatus()) {
try {
TakesScreenshot ts = (TakesScreenshot) driver;
File src = ts.getScreenshotAs(OutputType.FILE);
File dest = new File("screenshots/" + result.getName() + ".png");
dest.getParentFile().mkdirs();
Files.copy(src.toPath(), dest.toPath());
} catch (Exception e) {
e.printStackTrace();
}
}
}
}