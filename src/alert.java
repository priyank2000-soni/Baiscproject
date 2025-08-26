
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alert {

    public static void main(String[] args) {

      

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
     //  driver.get("https://www.qa-practice.com/elements/alert/alert");
     //  driver.get("https://www.qa-practice.com/elements/alert/confirm#");
        driver.get("https://www.qa-practice.com/elements/button/disabled");
       
     //  #simple alert
     //  driver.findElement(By.xpath("//*[text()='Click']")).click();
     //  Alert alert = driver.switchTo().alert();
    //   alert.accept();
       
        
       // Prompt alert
     //  driver.findElement(By.xpath("//*[text()='Click']")).click();
     //  Alert alert = driver.switchTo().alert();
     //  alert.dismiss();
       //driver.quit(); // Close browser after test.
        
       driver.findElement(By.xpath("//*[text()='Click']")).click();
       Alert alert = driver.switchTo().alert();
       alert.sendKeys("hii");
       alert.accept();
    }
}
