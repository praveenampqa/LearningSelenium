import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

public class SeleniumConfiq {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        String baseUrl= "https://id.atlassian.com/login";
        driver.get(baseUrl);
        String title= driver.getTitle();
        System.out.println(title);

        String currentUrl= driver.getCurrentUrl();
        System.out.println(currentUrl);

        String pageSource= driver.getPageSource();
        System.out.println(pageSource);

        driver.navigate().to("https://www.google.com/");

        driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();

        String handle= driver.getWindowHandle();
        System.out.println(handle);

        driver.findElement(By.linkText("English")).click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("input[data-ved=\"0ahUKEwiyh7mlj6STAxU5UaQEHXGDLXIQ19QECBg\"]")));

        loginBtn.click();

        //driver.quit();
        //driver.quit(); kill all the browsers and sessions


        //driver.findElement(By.xpath("//button[@class='css-9lx9cv']")).click();*/


    }
}

