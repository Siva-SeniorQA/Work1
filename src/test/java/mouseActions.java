import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class mouseActions {

    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        Actions actions=new Actions(driver);
//
//        WebElement computer=driver.findElement(By.xpath("/html/body/div[6]/div[2]/ul[1]/li[1]/a"));
//       WebElement notebook= driver.findElement(By.xpath("/html/body/div[6]/div[2]/ul[1]/li[1]/ul/li[2]/a"));
//       actions.moveToElement(computer).moveToElement(notebook).click().build().perform();

//       WebElement copy= driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
//
//       actions.doubleClick(copy).build().perform();

//        WebElement source=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p"));
//        WebElement destination=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
//
//        actions.dragAndDrop(source,destination).build().perform();

       WebElement right= driver.findElement(By.xpath("/html/body/div/section/div/div/div/p/span"));
      WebElement quit= driver.findElement(By.xpath("/html/body/ul/li[7]"));

      actions.contextClick(right).click(quit).build().perform();

        Alert alert=driver.switchTo().alert();
        alert.accept();


    }
}
