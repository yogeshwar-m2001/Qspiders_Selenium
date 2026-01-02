package TestNG.DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_Shopersstack {

	@DataProvider
	public String[][] registerDataProvider() {
		String[][] data = new String[5][6];

		data[0][0] = "Aravind";
		data[0][1] = "Krishnan";
		data[0][2] = "Male";
		data[0][3] = "9087654321";
		data[0][4] = "aravind.krishnan@gmail.com";
		data[0][5] = "@Aravind123";

		data[1][0] = "Meena";
		data[1][1] = "Lakshmi";
		data[1][2] = "Female";
		data[1][3] = "9123456780";
		data[1][4] = "meena.lakshmi@gmail.com";
		data[1][5] = "@Meena123";

		data[2][0] = "Rohit";
		data[2][1] = "Sharma";
		data[2][2] = "Male";
		data[2][3] = "9876543012";
		data[2][4] = "rohit.sharma@gmail.com";
		data[2][5] = "@Rohit123";

		data[3][0] = "Kavya";
		data[3][1] = "Ramesh";
		data[3][2] = "Female";
		data[3][3] = "9001122334";
		data[3][4] = "kavya.ramesh@gmail.com";
		data[3][5] = "@Kavya123";

		data[4][0] = "Vikram";
		data[4][1] = "Raj";
		data[4][2] = "Male";
		data[4][3] = "9556677889";
		data[4][4] = "vikram.raj@gmail.com";
		data[4][5] = "@Vikram123";

		return data;
	}

	@Test(dataProvider = "registerDataProvider")
	public void loginTest(String fname, String lName, String gender, String phno, String email, String pass)
			throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://shoppersstack.com/signup");
		driver.findElement(By.id("First Name")).sendKeys(fname);
		driver.findElement(By.id("Last Name")).sendKeys(lName);

		switch (gender) {
		case "Female":
			driver.findElement(By.id("Female")).click();
			break;

		case "Male":
			driver.findElement(By.id("Male")).click();
			break;
		}

		driver.findElement(By.id("Phone Number")).sendKeys(phno);
		driver.findElement(By.id("Email Address")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(pass);
		driver.findElement(By.id("Confirm Password")).sendKeys(pass);
		driver.findElement(By.id("Terms and Conditions")).click();
//		driver.findElement(By.id("Register")).click();
		driver.findElement(By.xpath("//button[@id='btnDisabled']")).click();
		Thread.sleep(6000);
		driver.quit();

	}

}
