package Learning_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;
import ObjectRepository.WelcomePage;


public class loginTest {
	@Test
	public void login() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		 WelcomePage wp = new WelcomePage(driver);
		 wp.getLoginLink().click();
		 
		 LoginPage lp = new LoginPage(driver);
		 lp.getEmailTf().sendKeys("yogeshwar.m2001@gmail.com");
		 lp.getPasswordTf().sendKeys("@Yogesh123");
		 lp.getLoginButton().click();
		 
		 HomePage hp = new HomePage(driver);
		 Assert.assertEquals(hp.getLogInDetail().getText(), "yogeshwar.m2001@gmail.com");
		 driver.quit();
		
	}
}
