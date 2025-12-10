package SeleniumProgramAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://training.saveetha.in/login/index.php");
		driver.findElement(By.cssSelector("#username")).sendKeys("22008489");
		driver.findElement(By.cssSelector("#password")).sendKeys("str");
		driver.findElement(By.cssSelector(".btn.btn-primary.btn-block.mt-3")).click();
		System.out.println("Login Success");
	}

}
