import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://artoftesting.com/samplesiteforselenium");
        driver.manage().window().maximize();

        /*driver.findElement(By.linkText("This is a link")).click();
        driver.navigate().back();

        WebElement tb=driver.findElement(By.id("fname"));
        tb.sendKeys("Hai");
        Thread.sleep(3000);
        tb.clear();

        driver.findElement(By.id("idOfButton")).click();

        WebElement radioF= driver.findElement(By.id("female"));
        boolean result;
        result=radioF.isSelected();
        System.out.println(result);

        radioF.click();
        System.out.println(radioF.isSelected());

        //isenabled
        System.out.println(radioF.getTagName());
        System.out.println(radioF.getText());
        System.out.println(radioF.getAttribute("value"));

        WebElement btn= driver.findElement(By.id("idOfButton"));
        Dimension size=btn.getSize();
        System.out.println(size);
        System.out.println(size.height);
        System.out.println(size.width);
        System.out.println(size.getHeight());
        System.out.println(size.getWidth());*/

        WebElement btn= driver.findElement(By.id("idOfButton"));
        Point p=btn.getLocation();
        System.out.println(p.x);
        System.out.println(p.y);

        Thread.sleep(3000);
        driver.close();

    }
}
