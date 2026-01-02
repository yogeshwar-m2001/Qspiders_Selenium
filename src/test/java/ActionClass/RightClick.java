package ActionClass;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Actions action = new Actions(driver);
		action.contextClick().perform();  // 		contextClick() -->  RightClick
		Robot robo = new Robot();
		robo.keyPress(KeyEvent.VK_UP);
		robo.keyRelease(KeyEvent.VK_UP);
		robo.keyPress(KeyEvent.VK_ENTER);
	}
}
