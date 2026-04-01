package selenium_basic;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
public class flipkartTest1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        int titleLength = title.length();
        System.out.println("Title Length: " + titleLength);
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        if (currentUrl.contains("flipkart")) {
            System.out.println("Correct Page Opened");
        } else {
            System.out.println("Wrong Page Opened");
        }

        String pageSource = driver.getPageSource();
        int pageLength = pageSource.length();
        System.out.println("Page Source Length: " + pageLength);

        driver.quit();
    }
}