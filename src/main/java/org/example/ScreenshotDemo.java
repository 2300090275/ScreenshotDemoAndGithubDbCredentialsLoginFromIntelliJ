package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotDemo {

    public static void main(String[] args) throws IOException {
        WebDriverManager.chromedriver().setup();

        // Step 2: Open Chrome browser
        WebDriver driver = new ChromeDriver();

        // Step 3: Open GitHub login page
        driver.get("https://github.com/login");

        // Step 4: Take screenshot
        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        // Step 5: Create screenshot folder
        Files.createDirectories(Paths.get("screenshots"));

        // Step 6: Save screenshot
        File destination = new File("screenshots/github.png");

        Files.copy(source.toPath(), destination.toPath(),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Screenshot captured successfully!");

        // Step 7: Close browser
        driver.quit();
    }
}