import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Frames {

    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://ui.vision/demo/webtest/frames/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        WebElement frame1=driver.findElement(By.xpath("/html/frameset/frame[1]"));
        driver.switchTo().frame(frame1);

        driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("Sivakumar");
        driver.switchTo().defaultContent();

        //WebElement frame2=driver.findElement(By.xpath("/html/frameset/frame[1]"));
        driver.switchTo().frame(1);

        driver.findElement(By.xpath("//*[@id=\"id2\"]/div/input")).sendKeys("Frame2");

        driver.switchTo().defaultContent();

       WebElement frame3= driver.findElement(By.xpath("/html/frameset/frameset/frame[2]"));
       driver.switchTo().frame(frame3);
         driver.findElement(By.xpath("//*[@id=\"id3\"]/div/input")).sendKeys("Frame3");

         WebElement iframe=driver.findElement(By.xpath("/html/body/center/iframe"));
         driver.switchTo().frame(iframe);
         driver.findElement(By.xpath("//*[@id=\"i9\"]/div[3]/div")).click();

    }
}