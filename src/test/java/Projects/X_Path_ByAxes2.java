package Projects;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_Path_ByAxes2 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=767035064135&hvpos=&hvnetw=g&hvrand=363729454849654225&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9183535&hvtargid=kwd-64107830&hydadcr=14452_2425617&gad_source=1");
//		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Shirts");
		
	}
}
