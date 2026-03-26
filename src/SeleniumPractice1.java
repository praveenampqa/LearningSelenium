import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumPractice1 {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();

        String baseUrl= "https://www.facebook.com/";
        driver.get(baseUrl);

        String title= driver.getTitle();
        int length= title.length();

        System.out.println("Title=" +title);
        System.out.println("Title length= " +length);

        String pageUrl= driver.getCurrentUrl();
        System.out.println(baseUrl.equals(pageUrl));

        String pageSource= driver.getPageSource();
        System.out.println(pageSource.length());

        driver.close();
    }
}
