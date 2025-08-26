import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragdrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.qa-practice.com/elements/dragndrop/boxes");
		
		Actions act = new Actions(driver);
		
		WebElement a = driver.findElement(By.xpath("//*[@id=\"rect-droppable\"]"));
		Thread.sleep(1000);
		WebElement b = driver.findElement(By.xpath("//*[@id=\"rect-draggable\"]"));

		act.dragAndDrop(b, a).perform();
		
		
	}

}
