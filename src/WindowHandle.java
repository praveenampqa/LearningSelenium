import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandle {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://omayo.blogspot.com/");

        driver.findElement(By.linkText("SeleniumTutorial")).click();
        Thread.sleep(3000);
        String handle= driver.getWindowHandle();
        Set<String> handles= driver.getWindowHandles();
        System.out.println(handle);
        System.out.println(handles);
        driver.close();
        /*driver.findElement(By.linkText("English")).click();
        driver.navigate().to("https://doodles.google/");
        Set<String> handless=driver.getWindowHandles();
        System.out.println(handless);*/



    }
}
