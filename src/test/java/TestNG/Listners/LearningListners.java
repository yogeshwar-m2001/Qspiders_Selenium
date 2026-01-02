package TestNG.Listners;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utilities.BaseTest;

@Listeners(generic_utilities.Listners_Impplementation.class)
public class LearningListners extends BaseTest {
	@Test
	public void searchProduct() {
		driver.findElement(By.name("q")).sendKeys("Laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Assert.assertEquals(driver.getTitle().contains("Facebook"), true);
	}
}
