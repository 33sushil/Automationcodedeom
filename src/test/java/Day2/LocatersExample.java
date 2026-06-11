package Day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatersExample {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opencart.com/");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		
		List<WebElement> dropdowns = driver.findElements(By.tagName("select"));
		
		System.out.println("Total Links: " + links.size());
		System.out.println("Total Images: " + images.size());
		System.out.println("Total Dropdowns: " + dropdowns.size());
	}
	
}
