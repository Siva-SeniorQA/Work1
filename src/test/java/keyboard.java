import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.security.Key;
import java.time.Duration;

public class keyboard {

    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://text-compare.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();


        driver.findElement(By.xpath("//*[@id=\"inputText1\"]")).sendKeys("Sivakumar");
        Actions actions=new Actions(driver);

        //CTrl+A

        actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).build().perform();

        //Ctrl+C

        actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();

        //Tab
        actions.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();

        //Ctrl+V
        actions.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();
    }
}
