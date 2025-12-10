package SeleniumProgramAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class No_of_anchors {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://leetcode.com/");
		List<WebElement> href = driver.findElements(By.tagName("a"));
		System.out.println("Number of Anchor Tags: " +href.size());
		
		
	}

}
