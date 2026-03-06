package orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangehrm.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//WebElement UserEmail= driver.findElement(By.name("username"));
	//WebElement password =driver.findElement(By.name("password"));
	//WebElement submitbutton=driver.findElement(By.xpath("//button[@type='submit']"));
	//page factory
	@FindBy(name="username")
	WebElement UserEmail;
	@FindBy(name="password")
	WebElement Userpassword;
	@FindBy(xpath="//button[@type='submit']")
	WebElement submitbutton;
	@FindBy(xpath="//p[@class='oxd-userdropdown-name']")
	WebElement Userdetails;
	@FindBy(css = ".oxd-userdropdown-icon")
	WebElement userdetailsDropdown;
	@FindBy(css = ".oxd-topbar-header-breadcrumb-module")
	WebElement dashboardtext;
	@FindBy(xpath = "//a[normalize-space()='About']")
	WebElement About;
	@FindBy(css = ".oxd-alert-content-text")
	WebElement invalidcredentialMessage;
	@FindBy(xpath="(//span[normalize-space()='Required'])[1]")
	WebElement errorMessageForUserNameWithBlankData;

	public void goTo()
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	public void logintoapplication(String email, String pasword)
	{
		UserEmail.sendKeys(email);
		Userpassword.sendKeys(pasword);
		submitbutton.click();
	}
	public void logintoapplicationWithoutUserNameAndPassword()
	{
		waitForWebElementToAppear(submitbutton);
		submitbutton.click();
	}
	public String getErrorMessageIfUsernameFIeldIsBlank()
	{
		waitForWebElementToAppear(errorMessageForUserNameWithBlankData);
		return errorMessageForUserNameWithBlankData.getText();
	}
	public String getErrorMessageForInvalidCredentials()
	{
		waitForWebElementToAppear(invalidcredentialMessage);
		return invalidcredentialMessage.getText();
	}
	public void verifyLoginPageuserDetail()
	{
		String username="Sephira Alita";
		String loggedinusername= Userdetails.getText();
		System.out.println("user details is  " +loggedinusername);
		if (username.equals(loggedinusername)) {
		    System.out.println("Both username are equal");
		} else {
		    System.out.println("received username and expected username are NOT equal");
		}
	}
	public void dashboardTest()
	{
		String dashboard="Dashboard";
		String dashboardActualtext=dashboardtext.getText();
		System.out.println("user details is  " +dashboardActualtext);
		if (dashboard.equals(dashboardActualtext)) {
		    System.out.println("Both text are equal");
		} else {
		    System.out.println("Both text are not equal");
		}
	}
	public void clickOnUserDetailsDropdown()
	{
		userdetailsDropdown.click();

	}
	public UserInfoDropDownCatalogue clickOnTheAbout()
	{
		About.click();
		UserInfoDropDownCatalogue userinfodropdownList= new UserInfoDropDownCatalogue(driver);
		return userinfodropdownList;


	}

}
