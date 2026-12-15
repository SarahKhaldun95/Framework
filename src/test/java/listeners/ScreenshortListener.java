package listeners;

import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshortListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("START  " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASS   " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("FAIL   " + result.getName() + " -> " + result.getThrowable().getMessage());
        if (!(result.getInstance() instanceof BaseTest test) || test.driver == null) {
            return;
        }
        WebDriver driver = test.driver;
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path file = Path.of("target", "screenshots", result.getName() + ".png");
            Files.createDirectories(file.getParent());
            Files.write(file, png);
            System.out.println("       screenshot: " + file.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("       could not save screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("SKIP   " + result.getName());
    }
}
