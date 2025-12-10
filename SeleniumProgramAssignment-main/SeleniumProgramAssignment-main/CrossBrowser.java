package SeleniumProgramAssignment;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowser {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Browser Name:");
		WebDriver driver = null;
		String browser = sc.nextLine();
		if(browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();	
		}
		else {
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		
		System.out.println("Browser is :" +browser);
		
		
	}

}
