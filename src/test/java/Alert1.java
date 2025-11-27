import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class Alert1 {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();

        Alert alert=driver.switchTo().alert();
        Thread.sleep(5000);
        alert.accept();

        driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();

        Thread.sleep(5000);
        driver.switchTo().alert().dismiss();

        driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();

        Thread.sleep(5000);
        driver.switchTo().alert().accept();

        driver.findElement(By.xpath("//*[@id=\"promptBtn\"]")).click();

        Alert alert2=driver.switchTo().alert();
        Thread.sleep(5000);
        alert2.sendKeys("Sivakumar");
        Thread.sleep(5000);
        alert2.dismiss();
        System.out.println("Successfully handled all types of alerts");


    }
}
