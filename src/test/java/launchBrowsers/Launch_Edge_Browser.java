package launchBrowsers;

import org.openqa.selenium.edge.EdgeDriver;

public class Launch_Edge_Browser {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver", "/home/yogesh/Downloads/edgedriver_linux64/msedgedriver");
		
		new EdgeDriver();
	}
}
