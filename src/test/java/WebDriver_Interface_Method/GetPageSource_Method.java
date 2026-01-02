package WebDriver_Interface_Method;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetPageSource_Method {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		String source = driver.getPageSource();
		
		System.out.println(source);
	}
}
