package selenium_basic;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Action_class {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/select.xhtml");
        Actions actions = new Actions(driver);
        WebElement countryDropdown = driver.findElement(By.id("j_idt87:country_label"));
        actions.moveToElement(countryDropdown).click().perform();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement countryOption = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("j_idt87:country_3"))
        );
        actions.moveToElement(countryOption).click().perform();
        WebElement searchBox = driver.findElement(By.id("j_idt87:auto-complete_input"));
        actions.moveToElement(searchBox).click().sendKeys("selenium").perform();
        List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul/li"))
        );
        for (WebElement option : suggestions) {
            if (option.getText().equalsIgnoreCase("selenium webdriver")) {
                actions.moveToElement(option).click().perform();
                break;
            }
        }

        System.out.println("Dropdown handled using Actions class!");
        driver.quit();
    }
}
