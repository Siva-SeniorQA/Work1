import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class Screenshot {

    public static void main(String[] args) {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--headless=new");

        WebDriver driver=new ChromeDriver(options);
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        TakesScreenshot ts=(TakesScreenshot) driver;//Initialization for screenshot
//        File source=ts.getScreenshotAs(OutputType.FILE);//capture screenshot as file type
//        File destination=new File("src/Screenshot/fullpage.jpg");//create destination file to store screenshot
//        source.renameTo(destination);

       WebElement specific= driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]"));
       File source=specific.getScreenshotAs(OutputType.FILE);
         File destination=new File("src/Screenshot/specific1.jpg");
         source.renameTo(destination);




    }
}
