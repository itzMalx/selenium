package com.test;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Utilites.ExcelUnits;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://demoblaze.com/");
    }

    @Test(
        dataProvider = "excelData",
        dataProviderClass = ExcelUnits.class
    )
    public void loginTest(String username, String password, String testType) {

        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();
       
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")))
                .sendKeys("Malavicka");

       
        driver.findElement(By.id("loginpassword")).sendKeys("12345678");

       
        driver.findElement(By.xpath("//button[text()='Log in']")).click();       
        if (testType.equalsIgnoreCase("valid")) {

            String actualText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")))
                    .getText();

            String expectedText = "Welcome Malavicka";

            System.out.println("Actual Welcome Text: " + actualText);

            Assert.assertEquals(actualText, expectedText,
                    "Valid login is failed");
        }

        
        else if (testType.equalsIgnoreCase("invalidUserName")) {

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String actualAlert = alert.getText();
            String expectedAlert = "User does not exist.";

            System.out.println("Alert Message: " + actualAlert);

            Assert.assertEquals(actualAlert, expectedAlert,
                    "Invalid username alert mismatch");

            alert.accept();
        }

        
        else if (testType.equalsIgnoreCase("invalidPassword")) {

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String actualAlert = alert.getText();
            String expectedAlert = "Wrong password.";

            System.out.println("Alert Message: " + actualAlert);

            Assert.assertEquals(actualAlert, expectedAlert,
                    "Invalid password alert mismatch");

            alert.accept();
        }

        System.out.println("Executed Scenario: " + testType);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}