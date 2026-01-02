package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/buttons");
		WebElement doubleClickButton = driver.findElement(By.id("doubleClickBtn"));
		WebElement rightClickButton = driver.findElement(By.id("rightClickBtn"));
//		WebElement clickButton = driver.findElement(By.id("fBlYK"));
		WebElement clickButton = driver.findElement(By.xpath("//button[text()='Click Me']"));
		Actions action = new Actions(driver);
		action.doubleClick(doubleClickButton).perform(); // doubleClickButton--> rightClick
		action.contextClick(rightClickButton).perform(); // contextClick--> rightClick
		action.click(clickButton).perform();
	}
}
