import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class Dropdown {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        //List< WebElement> country =driver.findElements(By.xpath("//*[@id=\"country\"]"));
        WebElement dropdown=driver.findElement(By.xpath("//*[@id=\"country\"]"));

        Select select=new Select(dropdown);

        List <WebElement> alldropdown=select.getOptions();

        for(WebElement drop:alldropdown)
        {
            String countryname=drop.getText();

            System.out.println(countryname);
            if(countryname.equals("India"))
            {
                drop.click();
                break;
            }
        }
        //select.selectByIndex(3);
        //select.selectByValue("japan");
        //select.selectByVisibleText("United Kingdom");
        //select.selectByContainsVisibleText("United");

       // driver.findElement(By.xpath("//*[@id=\"country\"]/option[2]")).click();

      WebElement county=  driver.findElement(By.xpath("//*[@id=\"country\"]"));




//        for(WebElement countrylist:country)
//        {
//            String countryname=countrylist.getText();
//            System.out.println(countryname);
//        }

    }
}
