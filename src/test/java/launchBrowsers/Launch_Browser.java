package launchBrowsers;

import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Launch_Browser {

	public static void launchChromeBrowser() {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		new ChromeDriver();
	}

	public static void launchFirefoxBrowser() {
		System.setProperty("webdriver.gecko.driver", "/home/yogesh/Downloads/geckodriver"); // Adjust if needed
		new FirefoxDriver();
	}

	public static void launchEdgeBrowser() {
		System.setProperty("webdriver.edge.driver", "/home/yogesh/Downloads/edgedriver_linux64/msedgedriver");
		new EdgeDriver();
	}

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		boolean flag = true;
		do {
			System.out.println("Please Enter Which Browser You Want to Open?");
			System.out.println("______________________________________________");
			System.out.println("\n1. Chrome\n2. Firefox\n3. Edge");

			System.out.print("\nEnter the input : ");

			int userInput = sc.nextInt();

			switch (userInput) {
			case 1:
				launchChromeBrowser();
				break;

			case 2:
				launchFirefoxBrowser();
				break;

			case 3:
				launchEdgeBrowser();
				break;

			case 4:
				System.out.println("Exiting program.");
				flag = false;
				break;

			}

		} while (flag);

	}
}
