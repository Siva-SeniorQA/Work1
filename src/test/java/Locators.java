import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import java.util.List;

public class Locators {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.facebook.com/");
//        driver.findElement(By.id("email")).sendKeys("siva@gmail.com");
//        driver.findElement(By.name("pass")).sendKeys("admin123");
//        driver.findElement(By.className("_4jy1")).click();

//        List<WebElement> anchor=driver.findElements(By.tagName("a"));
//        System.out.println(anchor.size());
//
//        for(int i=0;i<=anchor.size();i++)
//        {
//           String name= anchor.get(i).getText();
//            System.out.println(name);
//        }
//
//

        //driver.findElement(By.linkText("Messenge")).click();
        //driver.findElement(By.partialLinkText("Voting Information")).click();

        driver.findElement(By.cssSelector("input._9npi")).sendKeys("admin");

    }
}
