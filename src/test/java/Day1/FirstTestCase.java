package Day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://opencart.com/");

		if (driver.getPageSource().contains(driver.getTitle())) {
			System.out.println("Test Case Passed");
		} else {
			System.out.println("Test Case Failed");
		}
			
		driver.quit();
	}

}
