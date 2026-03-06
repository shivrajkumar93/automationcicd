package orangehrm;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import orangehrm.pageobjects.UserInfoDropDownCatalogue;
import orangehrm.testcomponentes.BaseTest;
import orangehrm.testcomponentes.Retry;

public class LoginPageTest extends BaseTest {

	@Test(dataProvider = "getdata", groups = "dataprovideruses",retryAnalyzer = Retry.class)
	public void submitOrderLogin(HashMap<String, String> input) throws IOException, InterruptedException
	{
		// TODO Auto-generated method stub
		//String username="Sephira Alita";
		//String About="About";
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.manage().window().maximize();
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//LandingPage landingpage= new LandingPage(driver);
		//LandingPage landingpage= launchApplication();
		//launchApplication();
		String email = input.get("email");
	    String password = input.get("password");

	    System.out.println(email + " | " + password);
		landingpage.logintoapplication(input.get("email"), input.get("password"));
		landingpage.dashboardTest();
		landingpage.clickOnUserDetailsDropdown();

		UserInfoDropDownCatalogue userinfodropdownList= new UserInfoDropDownCatalogue(driver);

		userinfodropdownList.clickOnTheAbout();
		userinfodropdownList.detailsAfterClickOnAbout();
		//userinfodropdownList.comapnyDetialsOnAbout();
		userinfodropdownList.clickOnCloseButtonPresentOnAboutPopup();
		//driver.close();
	}



	@DataProvider
	public Object[][] getdata() throws IOException
	{
//		HashMap<String, String> map =new HashMap<String, String>();
//		map.put("email", "Admin");
//		map.put("password", "admin123");
//		HashMap<String, String> map1 =new HashMap<String, String>();
//		map1.put("email", "shivraj");
//		map1.put("password", "Mayank@123");
		//return new Object[][] {{"Admin","admin123"},{"shivraj","Mayank@123"}};
		List<HashMap<String, String>> data =getJsonDataTOMap(System.getProperty("user.dir")+"\\src\\test\\java\\orangehrm\\data\\orangehrm.json");
		//return new Object[][] {{map},{map1}};
		return new Object[][] {{data.get(0)},{data.get(1)}};

	}
}
