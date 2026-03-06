package orangehrm;

import java.io.IOException;

import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import orangehrm.testcomponentes.BaseTest;
import orangehrm.testcomponentes.Retry;

public class ErrorValidationForLogin extends BaseTest {

	@Test(groups = {"LoginErrorValidation"})
	public void submitOrderLogin() throws IOException, InterruptedException
	{


		landingpage.logintoapplication("Admin", "admin1233");
		Assert.assertEquals("Invalid credentials", landingpage.getErrorMessageForInvalidCredentials());

	}

	@Test
	public void tryToLoginWithoutAddingCredentials()
	{
		landingpage.logintoapplicationWithoutUserNameAndPassword();
		Assert.assertEquals("Required", landingpage.getErrorMessageIfUsernameFIeldIsBlank());
	}
	@Test(retryAnalyzer = Retry.class)
	public void submitOrderLogi() throws IOException, InterruptedException
	{


		landingpage.logintoapplication("Admin", "admin1233");
		Assert.assertEquals("Invalid credentialdfs", landingpage.getErrorMessageForInvalidCredentials());

	}

}
