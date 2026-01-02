package WebDriver_Interface_Method;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle_Method {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		
		String title = driver.getTitle();
		
		if (title.equals("Instagram")) {
			System.out.println("Test case is Pass...");
		} else {
			System.out.println("Test cse is fail");
		}
	}
}
