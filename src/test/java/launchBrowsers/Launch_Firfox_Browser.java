package launchBrowsers;

import org.openqa.selenium.firefox.FirefoxDriver;

public class Launch_Firfox_Browser {
	
	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","/home/yogesh/Downloads/geckodriver");
		
		new FirefoxDriver();
	}

}
