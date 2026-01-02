package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_Path_ByDependent {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=767035064135&hvpos=&hvnetw=g&hvrand=2533062033872180933&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9185283&hvtargid=kwd-64107830&hydadcr=14452_2425617&gad_source=1");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("laptop");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		WebElement price = driver.findElement(By.xpath("//span[text()='HP 15, 13th Gen Intel Core i7-1355U (16GB DDR4, 512GB SSD) FHD, Anti-Glare, 15.6’’/39.6cm, Win11, M365(1yr)* Office 24, Silver, 1.59kg, Iris Xe, FHD Camera w/Shutter, Backlit Laptop fd0468tu/fd0515tu']/../../../..//span[@class='a-price-whole']"));
		System.out.println(price.getText());
	}
}
