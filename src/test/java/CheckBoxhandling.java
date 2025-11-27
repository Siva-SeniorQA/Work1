import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

public class CheckBoxhandling {

    public static void main(String[] args) {

        ChromeOptions options=new ChromeOptions();
        //options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
        //options.addArguments("--incognito");
        options.setAcceptInsecureCerts(true);
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://expired.badssl.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        List<WebElement> checkbox=driver.findElements(By.xpath("//input[@class=\"form-check-input\"][@type=\"checkbox\"]"));
        for(int i=5;i<checkbox.size();i++)
        {
            checkbox.get(i).click();
        }



























    }
}
