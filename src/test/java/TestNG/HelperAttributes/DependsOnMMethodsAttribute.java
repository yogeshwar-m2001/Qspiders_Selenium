package TestNG.HelperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMMethodsAttribute {
	@Test(dependsOnMethods = "register")
	public void login() {
		Reporter.log("Login is Pass..", true);
	}

	@Test
	public void register() {
		Reporter.log("register is Pass..", true);
	}

	@Test(dependsOnMethods = { "register", "login" })
	public void purchase() {
		Reporter.log("purchase is Pass..", true);
	}
}
