import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class DdMultiSelect {
    static void main(String[] args) throws InterruptedException{

        WebDriver driver= new ChromeDriver();
        driver.get("https://artoftesting.com/samplesiteforselenium");
        driver.manage().window().maximize();

        //Select class will work only with the <select> tag.
        //Create a select object

        WebElement dd= driver.findElement(By.id("testingDropdown"));
        Select select= new Select(dd);
        //select.selectByIndex(2);
        //select.selectByVisibleText("Database Testing");
        select.selectByValue("Performance");
        select.deselectByValue("Performance");

        //driver.manage().timeouts().getImplicitWaitTimeout();
        //WebDriverWait wait = new WebDriverWait().until()
        //Wait wait= new FluentWait(driver).withTimeout(10, )
        //Thread.sleep(3000);

        /*List<WebElement> dds= select.getOptions();
        System.out.println(dds.size());

        for(WebElement e: dds){
            System.out.println(e.getText());
        }*/


        Thread.sleep(3000);
        driver.quit();

    }
}
