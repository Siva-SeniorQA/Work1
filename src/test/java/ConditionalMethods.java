import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

//        boolean result=driver.findElement(By.xpath("//*[@id=\"male\"]")).isSelected();
//        System.out.println(result);
//        WebElement radio=driver.findElement(By.xpath("//*[@id=\"male\"]"));
//        radio.click();
//        boolean result1=radio.isSelected();
//        System.out.println(result1);

      boolean result=  driver.findElement(By.xpath("//*[@id=\"HTML5\"]/div[1]/button")).isEnabled();
        System.out.println(result);
      boolean result1=  driver.findElement(By.xpath("//*[@id=\"HTML5\"]/h2")).isDisplayed();
        System.out.println(result1);

        String Exp_title="Dynamic Button";

        String actual_title=driver.findElement(By.xpath("//*[@id=\"HTML5\"]/h2")).getText();

        if(Exp_title.equals(actual_title))
        {
            System.out.println("Pass");
        }
        else
        {
            System.out.println("fail");
        }
    }
}
