package Day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		try {
			driver.get("https://www.google.com");
			System.out.println("Page title: " + driver.getTitle());
		} finally {
//			driver.quit();
		}
	}
}
