package SeleniumAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulShetty {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@id=\"radio-btn-example\"]/fieldset/label[3]/input")).click();
		
		System.out.println("Radio Button 3 Selected");
		
		driver.findElement(By.xpath("//*[@id=\"checkBoxOption1\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"checkBoxOption3\"]")).click();
		
		System.out.println("Radio 1 and Radio 3 are selected");
		
	}

}
