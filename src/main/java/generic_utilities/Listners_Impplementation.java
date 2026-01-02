package generic_utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listners_Impplementation implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);

		TakesScreenshot ts = (TakesScreenshot) BaseTest.sDriver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/Shoppersstack/"
						+ java_utilites.getName() + ".png");
		try {
			FileHandler.copy(src, desti);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
