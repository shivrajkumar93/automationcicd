package orangehrm.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents {


	WebDriver driver;
	public AbstractComponents(WebDriver driver)
	{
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
	public void clickAndSearchDashboard(String searchvalue)
	{
		Search.click();
		Search.sendKeys(searchvalue);
	}
	public void clickOnHelp()
	{
		Help.click();
	}
	public void clickOnAdmin()
	{
		Admin.click();
	}
	public void clickOnPIM()
	{
		PIM.click();
	}
	public void clickOnLeave()
	{
		Leave.click();
	}
	public void clickOnTime()
	{
		Time.click();
	}
	public void clickOnRecruitment()
	{
		Recruitment.click();
	}
	public void clickOnMyInfo()
	{
		MyInfo.click();
	}
	public void clickOnPerformance()
	{
		Performance.click();
	}

	public void clickOnDashboard()
	{
		Dashboard.click();
	}
	public void clickOnDirectory()
	{
		Directory.click();
	}
	public void clickOnMaintenance()
	{
		Maintenance.click();
	}
	public void clickOnClaim()
	{
		Claim.click();
	}
	public void clickOnBuzz()
	{
		Buzz.click();
	}
	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForWebElementToAppear(WebElement findBy)
	{
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	public void waitForElementToDisplayed(By findBy)
	{
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(findBy));
	}
}
