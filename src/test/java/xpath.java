import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//button[starts-with(text(),'ST')]")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//button[starts-with(text(),'ST')]")).click();
        Thread.sleep(5000);
    }
}
