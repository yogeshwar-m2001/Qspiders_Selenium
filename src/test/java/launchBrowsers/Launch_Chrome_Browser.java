package launchBrowsers;

import org.openqa.selenium.chrome.ChromeDriver;

public class Launch_Chrome_Browser {
	public static void main(String[] args) {
//		Set the path of driver executable file
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		
//		Launch the browser
		new ChromeDriver();
	}
}