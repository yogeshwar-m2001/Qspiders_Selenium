package TestNG.DataDrivenTesting;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class multipleDataDriven {
	@DataProvider
	public String[][] Data_Provider_Data() throws Exception {
		FileInputStream fis = new FileInputStream(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/main/resources/RegisterDataProvider.xlsx");

		Workbook book = WorkbookFactory.create(fis);

		Sheet sheet = book.getSheet("MultipleDataForLoging");

		int row_num = sheet.getPhysicalNumberOfRows();
		int col_num = sheet.getRow(0).getPhysicalNumberOfCells();

		String[][] data = new String[row_num - 1][col_num];

		for (int i = 1; i < row_num; i++) {
			for (int j = 0; j < col_num; j++) {
				data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
			}

		}

		return data;

	}

	@Test(dataProvider = "Data_Provider_Data")
	public void registerData(String firstName, String lastName, String gender, String phno, String email, String pass)
			throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(90));
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.xpath("//button[@id='loginBtn']")).click();
		driver.findElement(By.xpath("(//span[@class='MuiButton-label'])[2]")).click();
		driver.findElement(By.id("First Name")).sendKeys(firstName);
		driver.findElement(By.id("Last Name")).sendKeys(lastName);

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
