package orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangehrm.AbstractComponents.AbstractComponents;

public class DashboardPage extends AbstractComponents{

	WebDriver driver;
	public DashboardPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css = ".bi-chevron-left")
	WebElement hideMenubutton;
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search;
	@FindBy(css=".bi-question-lg")
	WebElement Help;
	@FindBy(xpath = "//button[@title='Assign Leave']")
	WebElement AssignLeave;
	@FindBy(xpath="//button[@title='Leave List']")
	WebElement LeaveList;
	@FindBy(xpath="//button[@title='Timesheets']")
	WebElement Timesheets;
	@FindBy(xpath="//button[@title='Apply Leave']")
	WebElement ApplyLeave;
	@FindBy(xpath="//button[@title='My Leave']")
	WebElement MyLeave;
	@FindBy(xpath="//button[@title='My Timesheet']")
	WebElement MyTimesheet;
	@FindBy(css = ".orangehrm-attendance-card-action")
	WebElement timerIcon;
	@FindBy(xpath = "//span[normalize-space()='Admin']")
	WebElement Admin;
	@FindBy(xpath = "//span[normalize-space()='PIM']")
	WebElement PIM;
	@FindBy(xpath = "//span[normalize-space()='Leave']")
	WebElement Leave;
	@FindBy(xpath = "//span[normalize-space()='Time']")
	WebElement Time;
	@FindBy(xpath = "//span[normalize-space()='Recruitment']")
	WebElement Recruitment;
	@FindBy(xpath = "//span[normalize-space()='My Info']")
	WebElement MyInfo;
	@FindBy(xpath = "//span[normalize-space()='Dashboard']")
	WebElement Dashboard;
	@FindBy(xpath="//span[normalize-space()='Directory']")
	WebElement Directory;
	@FindBy(xpath="//span[normalize-space()='Maintenance']")
	WebElement Maintenance;
	@FindBy(xpath="//span[normalize-space()='Claim']")
	WebElement Claim;
	@FindBy(xpath="//span[normalize-space()='Buzz']")
	WebElement Buzz;
	@FindBy(xpath="//span[normalize-space()='Performance']")
	WebElement Performance;
	@Override
	public void clickAndSearchDashboard(String searchvalue)
	{
		Search.click();
		Search.sendKeys(searchvalue);
	}
	@Override
	public void clickOnHelp()
	{
		Help.click();
	}
	@Override
	public void clickOnAdmin()
	{
		Admin.click();
	}
	@Override
	public void clickOnPIM()
	{
		PIM.click();
	}
	@Override
	public void clickOnLeave()
	{
		Leave.click();
	}
	@Override
	public void clickOnTime()
	{
		Time.click();
	}
	@Override
	public void clickOnRecruitment()
	{
		Recruitment.click();
	}
	@Override
	public void clickOnMyInfo()
	{
		MyInfo.click();
	}
	@Override
	public void clickOnPerformance()
	{
		Performance.click();
	}

	@Override
	public void clickOnDashboard()
	{
		Dashboard.click();
	}
	@Override
	public void clickOnDirectory()
	{
		Directory.click();
	}
	@Override
	public void clickOnMaintenance()
	{
		Maintenance.click();
	}
	@Override
	public void clickOnClaim()
	{
		Claim.click();
	}
	@Override
	public void clickOnBuzz()
	{
		Buzz.click();
	}
}
