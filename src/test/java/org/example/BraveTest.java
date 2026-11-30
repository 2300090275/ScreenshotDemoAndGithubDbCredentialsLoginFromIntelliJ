package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class BraveTest  {
@Test
    public void BraveTest(){

        System.out.println("Opening Amazon in Brave");

        ChromeOptions options = new ChromeOptions();

        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.amazon.in/");

        System.out.println("Page Title: " + driver.getTitle());

        driver.close();
    }
}