package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import testComponents.BaseTest;
import testComponents.Retry;

public class ErrorValidationTest extends BaseTest {
	

	@Test(groups= {"errorHandling"},retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException, InterruptedException {
		landingPage.loginApplication("dhananjay1.more@gmail.com", "India@20");
		Assert.assertEquals("Incorrect email password.", landingPage.getErrorMessage());

		
	}

}
