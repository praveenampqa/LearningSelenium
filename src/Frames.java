import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://omayo.blogspot.com/");

        driver.switchTo().frame("iframe2");
        driver.findElement(By.linkText("Selenium IDE")).click();

        driver.switchTo().defaultContent();
        driver.findElement(By.id("ta1")).sendKeys("Hai...bla.bla..bal...");

        Thread.sleep(3000);
        driver.quit();

    }
}
