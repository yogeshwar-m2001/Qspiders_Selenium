package WebDriver_Interface_Method;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Method {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();

//		driver.manage().window().maximize();  // Maximize
//		driver.manage().window().fullscreen(); //Full Screen
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		System.out.println(size.getWidth() + " Width");
		System.out.println(size.getHeight() + " Height");

		Point position = driver.manage().window().getPosition();
		System.out.println(position);
		System.out.println(position.getX() + " X axis");
		System.out.println(position.getY() + " Y axis");
	}
}
