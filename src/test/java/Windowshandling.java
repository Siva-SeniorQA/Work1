import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class Windowshandling {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();

        Set<String> allwindows=driver.getWindowHandles();
        System.out.println(allwindows);
        for(String window:allwindows)
        {
         String windowtitle   =driver.switchTo().window(window).getTitle();
            System.out.println(windowtitle);

            if(windowtitle.equals("Human Resources Management Software | HRMS | OrangeHRM"))
            {
                driver.findElement(By.xpath("//*[@id=\"navbarNav\"]/ul[2]/li[2]/a/button")).click();
                driver.findElement(By.xpath("//*[@id=\"Form_getForm_FullName\"]")).sendKeys("Sivakumar");
                driver.close();
            }
        }


    }
}
