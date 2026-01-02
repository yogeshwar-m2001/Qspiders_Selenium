package TestNG.DataDrivenTesting;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SingleDataDriven {
	@Test
	public void registerTest() throws Exception {
		// Create java representation object for excel file
		FileInputStream fis = new FileInputStream(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/main/resources/RegisterDataProvider.xlsx");

		// Open the workbook in read mode
		Workbook book = WorkbookFactory.create(fis);

		// Go to the specific sheet by using sheet name
		Sheet sheet = book.getSheet("RegisterData");

		// Go to the specific row by using index
		Row row = sheet.getRow(1);

		// Go to the specific row by using index
		Cell cell = row.getCell(0);

		// Fetch the details from cell
		String firstName = cell.getStringCellValue();
		String lastName = row.getCell(1).getStringCellValue();
		String gender = row.getCell(2).getStringCellValue();
		String phno = row.getCell(3).getStringCellValue();
		String email = row.getCell(4).getStringCellValue();
		String pass = row.getCell(5).getStringCellValue();

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://shoppersstack.com/signup");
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
