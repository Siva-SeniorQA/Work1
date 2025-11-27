import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class javaScriptExecutor {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
       WebElement start= driver.findElement(By.xpath("//*[@id=\"HTML5\"]/div[1]/button"));
        JavascriptExecutor js=(JavascriptExecutor) driver;
       // js.executeScript("arguments[0].click();",start);
       WebElement text= driver.findElement(By.xpath("//*[@id=\"name\"]"));
       //js.executeScript("arguments[0].value='Sivakumar';",text);
        js.executeScript("window.scrollBy(0,1500);");
        Thread.sleep(5000);
        js.executeScript("window.scrollBy(0,-1500);");

        WebElement upload=driver.findElement(By.xpath("//*[@id=\"HTML15\"]/h2"));
        js.executeScript("arguments[0].scrollIntoView();",upload);

        js.executeScript("document.body.style.zoom='150%' ");


    }
}
