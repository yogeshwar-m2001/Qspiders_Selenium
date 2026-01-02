package WebDriver_Interface_Method;

import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_Method {
 public static void main(String[] args) throws Exception {
	 System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
	 ChromeDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.facebook.com/");
	 Thread.sleep(2000);
	 driver.navigate().back();
	 Thread.sleep(2000);
	 driver.navigate().forward();
	 Thread.sleep(2000);
	 driver.navigate().refresh();
	 Thread.sleep(2000);
	 driver.navigate().to("https://www.facebook.com/r.php?entry_point=login");
	 driver.close();
}
}
