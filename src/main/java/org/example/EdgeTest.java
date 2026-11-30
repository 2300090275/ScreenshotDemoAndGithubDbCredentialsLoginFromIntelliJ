package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeTest {

    public static void main(String[] args) {

        System.out.println("Opening Amazon in Edge");

        WebDriver driver = new EdgeDriver();

        driver.get("https://www.amazon.in/");

        System.out.println("Page Title: " + driver.getTitle());

        driver.close();
    }
}