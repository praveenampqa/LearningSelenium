import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class SwitchTo {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://omayo.blogspot.com/");
        driver.findElement(By.linkText("SeleniumTutorial")).click();
        Set<String> handles= driver.getWindowHandles();
        System.out.println(handles);
        for (String a: handles){
            driver.switchTo().window(a);
            System.out.println(a);
        }

    }
}
