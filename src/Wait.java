import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

public class Wait {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();

        // implicit wait: driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://artoftesting.com/samplesiteforselenium");

       /* //Explicit wait
        WebDriverWait wait= new WebDriverWait(driver,30);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("testingDropdown")));*/

        //Fluent wait
        FluentWait<WebDriver> wait1=new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(5))
                .ignoring(NoSuchElementException.class);

        WebElement element = wait1.until(d ->
                d.findElement(By.id("testingDropdown"))
        );

        driver.quit();
    }
}
