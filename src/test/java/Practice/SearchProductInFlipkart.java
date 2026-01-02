package Practice;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SearchProductInFlipkart {
	@DataProvider
	public String[] searchDataProvider() {
		String[] data = new String[50];
		data[0] = "iPhone 15 Pro Max";
		data[1] = "Samsung Galaxy S24 Ultra";
		data[2] = "OnePlus 12 5G";
		data[3] = "Google Pixel 9 Pro";
		data[4] = "Redmi Note 13 Pro+";
		data[5] = "Realme Narzo 70 Pro";
		data[6] = "Vivo V30 Pro";
		data[7] = "Oppo Reno 12 5G";
		data[8] = "Poco F6 5G";
		data[9] = "Motorola Edge 50 Fusion";
//		data[10] = "Asus ROG Phone 8";
//		data[11] = "Nothing Phone 2a";
//		data[12] = "Infinix GT 20 Pro";
//		data[13] = "Tecno Camon 30 5G";
//		data[14] = "Lava Agni 3 5G";
//		data[15] = "HP Pavilion Laptop i5 12th Gen";
//		data[16] = "Dell Inspiron 15 Ryzen 7";
//		data[17] = "Lenovo IdeaPad Slim 5";
//		data[18] = "Asus Vivobook 16 OLED";
//		data[19] = "Acer Nitro 5 Gaming Laptop";
//		data[20] = "Apple MacBook Air M3";
//		data[21] = "Sony WH-1000XM5 Headphones";
//		data[22] = "boAt Airdopes 141";
//		data[23] = "JBL Tune 760NC";
//		data[24] = "Noise ColorFit Pro 5";
//		data[25] = "Fire-Boltt Phoenix Smartwatch";
//		data[26] = "Apple Watch Series 9";
//		data[27] = "Samsung Galaxy Watch 7";
//		data[28] = "Mi Smart Band 9";
//		data[29] = "Canon EOS 200D DSLR";
//		data[30] = "Nikon Z50 Mirrorless Camera";
//		data[31] = "GoPro Hero 13";
//		data[32] = "Sony Alpha ZV-E10";
//		data[33] = "Samsung 4K QLED TV 55 inch";
//		data[34] = "LG OLED TV 65 inch";
//		data[35] = "Mi TV 5X 50 inch";
//		data[36] = "OnePlus Q2 Pro 65 inch TV";
//		data[37] = "IFB 7kg Washing Machine";
//		data[38] = "Bosch 8kg Front Load Washer";
//		data[39] = "Whirlpool Refrigerator 265L";
//		data[40] = "Samsung Double Door Fridge";
//		data[41] = "Dyson V15 Vacuum Cleaner";
//		data[42] = "Philips Hair Dryer BHD350";
//		data[43] = "Prestige Pressure Cooker 5L";
//		data[44] = "Bajaj Mixer Grinder 750W";
//		data[45] = "Kent RO Water Purifier";
//		data[46] = "Mi Air Purifier 4";
//		data[47] = "Boat Stone 1200 Bluetooth Speaker";
//		data[48] = "Sony SRS-XE300 Portable Speaker";
//		data[49] = "Apple iPad Air 6th Gen";

		return data;
	}

	@Test(dataProvider = "searchDataProvider" 
			)
	public void searchProduct(String product) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		WebElement searchBar = driver.findElement(By.name("q"));
		searchBar.sendKeys(product);
		Robot robo = new Robot();
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File Desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Flipkart/" + product + ".png");
		FileHandler.copy(src, Desti);
		driver.quit();

	}

}
