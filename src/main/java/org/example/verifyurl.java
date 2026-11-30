package org.example;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class verifyurl {

    public static void main(String[] args) {

        System.out.println("Verification of Amazon URL");

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.amazon.in/");

        System.out.println("Amazon opened successfully");

        driver.close();
    }
}