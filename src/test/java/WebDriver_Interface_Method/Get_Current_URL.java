package WebDriver_Interface_Method;

import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Current_URL {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		
		String currentUrl = driver.getCurrentUrl();
		
		if (currentUrl.contains("instagram")) {
			System.out.println("Test case is pass..");
		} else {
			System.out.println("test case is fail...");
		}
	}
}
