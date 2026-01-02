package generic_utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {

	public WebDriver driver;
	public static WebDriver sDriver;

	@Parameters("browser")
	@BeforeClass
	public void launchBrowser(String browser) {
		switch (browser) {
		case "Chrome":
			driver = new ChromeDriver();
			break;

		case "FireFox":
			driver = new FirefoxDriver();
			break;

		case "Edge":
			driver = new EdgeDriver();
			break;
		}

		driver.get("https://demowebshop.tricentis.com/");
		sDriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	@BeforeMethod
	public void Login() {
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("yogeshwar.m2001@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("@Yogesh123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}

	@AfterMethod
	public void Logout() {
		driver.findElement(By.linkText("Log out")).click();
	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}

}
