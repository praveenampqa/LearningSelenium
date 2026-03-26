import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.swing.text.Position;

public class WindowSize {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.youtube.com/");
        Dimension d= driver.manage().window().getSize();
        System.out.println(d);

        driver.manage().window().minimize();
        Thread.sleep(3000);

        driver.manage().window().maximize();
        Thread.sleep(3000);


        Point p= driver.manage().window().getPosition();
        System.out.println(p);

        Point p1= new Point(10,10);
        driver.manage().window().setPosition(p1);


        Thread.sleep(3000);
        driver.quit();
    }
}
