import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Set;

public class SeleniumPractice2 {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://en.wikipedia.org/");
        driver.findElement(By.linkText("Donate")).click();
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().to("https://en.wikipedia.org/");
        driver.navigate().refresh();

        Set<String> handles= driver.getWindowHandles();
        driver.close();
    }
}
