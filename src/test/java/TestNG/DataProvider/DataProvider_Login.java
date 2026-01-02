package TestNG.DataProvider;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_Login {
	@DataProvider
	public String[][] loginDataProvider() {
		String[][] data = new String[5][2];

		data[0][0] = "aravind.krishnan@gmail.com";
		data[0][1] = "@Aravind123";

		data[1][0] = "meena.lakshmi@gmail.com";
		data[1][1] = "@Meena123";

		data[2][0] = "rohit.sharma@gmail.com";
		data[2][1] = "@Rohit123";

		data[3][0] = "kavya.ramesh@gmail.com";
		data[3][1] = "@Kavya123";

		data[4][0] = "vikram.raj@gmail.com";
		data[4][1] = "@Vikram123";

		return data;
	}

	@Test(dataProvider = "loginDataProvider")
	public void loginTest(String email, String pass) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
		driver.get("https://shoppersstack.com/user-signin");

		driver.findElement(By.xpath("//input[@name='Email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys(pass);
		driver.findElement(By.xpath("//button[@id='Login']")).click();
		Thread.sleep(10000);
		WebElement navNar = driver.findElement(By.xpath("//section[@class='navbar_navbar__eiNcb']"));
		File src = navNar.getScreenshotAs(OutputType.FILE);
		File desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/Shoppersstack/"
						+ email + ".png");
		FileHandler.copy(src, desti);
		driver.quit();
	}
}
