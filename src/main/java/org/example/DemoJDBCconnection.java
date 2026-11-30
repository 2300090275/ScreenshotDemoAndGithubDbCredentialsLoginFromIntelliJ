
package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoJDBCconnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/qadbt";
        String dbUser = "root";
        String dbPassword = "root";

        WebDriver driver = null;

        try {

            // STEP 1: Connect to MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    url, dbUser, dbPassword
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

            // STEP 2: Display complete database table
            System.out.println("\n========== GIT CREDENTIALS TABLE ==========");

            String tableQuery =
                    "SELECT name, username FROM gitcredentials";

            Statement st = con.createStatement();
            ResultSet tableRs = st.executeQuery(tableQuery);

            System.out.printf("%-15s %-20s%n",
                    "NAME", "USERNAME");

            System.out.println("-------------------------------------");

            while (tableRs.next()) {

                System.out.printf("%-15s %-20s%n",
                        tableRs.getString("name"),
                        tableRs.getString("username"));
            }

            tableRs.close();
            st.close();

            System.out.println("=====================================");

            // STEP 3: Fetch Pravallika's record
            String query =
                    "SELECT username, password FROM gitcredentials " +
                            "WHERE name = ? LIMIT 1";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "Pravallika");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String username = rs.getString("username");
                String password = rs.getString("password");

                System.out.println("\nPravallika's credentials fetched!");
                System.out.println("Username: " + username);
                System.out.println("Password: ********");

                // STEP 4: Configure Edge browser
                System.out.println("\nOpening Microsoft Edge...");

                driver = new EdgeDriver();
                driver.manage().window().maximize();

                WebDriverWait wait = new WebDriverWait(
                        driver, Duration.ofSeconds(20)
                );

                // STEP 5: Open GitHub
                driver.get("https://github.com/login");

                System.out.println("GitHub opened successfully!");

                // STEP 6: Enter username
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("login_field")
                        )
                ).sendKeys(username);

                // STEP 7: Enter password
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("password")
                        )
                ).sendKeys(password);

                System.out.println("Login fields filled successfully!");

                // STEP 8: Click Sign in
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.name("commit")
                        )
                ).click();

                System.out.println("Sign in button clicked!");

            } else {

                System.out.println("Pravallika record not found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            // STEP 9: Close browser if needed
            // Uncomment below if you want Selenium to close Edge automatically

            /*
            if (driver != null) {
                driver.quit();
            }
            */
        }
    }
}
