import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver= new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Alerts.html");

        /*driver.findElement(By.cssSelector("[class='btn btn-danger']")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().accept();*/

        /*driver.findElement(By.cssSelector("a[href='#CancelTab']")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button[class='btn btn-primary']")).click();
        driver.switchTo().alert().dismiss();*/

        driver.findElement(By.cssSelector("a[href='#Textbox']")).click();
        driver.findElement(By.cssSelector("button[class='btn btn-info']")).click();
        //String text= driver.switchTo().alert().getText();
        //System.out.println(text);
        org.openqa.selenium.Alert a=driver.switchTo().alert();
        System.out.println(a.getText());
        a.sendKeys("I am writing");
        a.accept();


        Thread.sleep(7000);
        //driver.quit();
    }
}
