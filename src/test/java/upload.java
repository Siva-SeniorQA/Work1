import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class upload {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.xpath("//*[@id=\"singleFileInput\"]")).sendKeys("C:\\Users\\Sushanth\\Downloads\\doc.docx");


        //driver.findElement("//*[@id=\"PageList1\"]/div/ul/li[3]/a").click();

        driver.findElement(By.xpath("//*[@id=\"PageList1\"]/div/ul/li[3]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"inputText\"]")).sendKeys("Project description: Texas Roadhouse is an American steakhouse chain that specializes in steaks in a Texan and Southwestern cuisine style. It is a subsidiary of Texas Roadhouse Inc, which has two other concepts (Bobbi's 33 and Jaggers) and is headquartered in Louisville, Kentucky. As of August 2021, the chain ");
        driver.findElement(By.xpath("//*[@id=\"generateTxt\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"txtDownloadLink\"]")).click();
    }
}
