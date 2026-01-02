package TestNG.HelperAttributes;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority = 0)
	public void Login() {
		System.out.println("Login");
	}

	@Test(priority = 1)
	public void AddToCart() {
		System.out.println("AddToCart");
	}

	@Test(priority = 2)
	public void CheckOut() {
		System.out.println("CheckOut");
	}

	@Test(priority = 3)
	public void Logout() {
		System.out.println("Logout");
	}
}
