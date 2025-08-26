import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;


class CheckboxTest {

	 public static void main(String[] args)
	  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.qa-practice.com/elements/checkbox/single_checkbox");
		driver.get("https://www.qa-practice.com/elements/checkbox/mult_checkbox");

	
		List<WebElement> checkbox = driver.findElements(By.xpath("//*[@class='form-check form-check-inline']"));
		for(int i=2; i<checkbox.size(); i++)
		{
			checkbox.get(i).click();
			
		}
		
		//simple
	// WebElement msgButton =driver.findElement(By.xpath("//*[@id='id_checkbox_0']"));
  //   msgButton.click();
     
   //  driver.findElement(By.xpath("//*[@id='submit-id-submit']")).click();

		
		//driver.findElement(By.xpath("//*[@id='id_checkbox_0']"))
     
     
     // Optional: Wait for confirmation element to appear
   
}    
     }
