package orangehrm.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangehrm.AbstractComponents.AbstractComponents;

public class UserInfoDropDownCatalogue extends AbstractComponents{

	WebDriver driver;
	public UserInfoDropDownCatalogue(WebDriver driver)
	{
		super(driver);

		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//WebElement UserEmail= driver.findElement(By.name("username"));
	//WebElement password =driver.findElement(By.name("password"));
	//WebElement submitbutton=driver.findElement(By.xpath("//button[@type='submit']"));
	//page factory
	@FindBy(css=".oxd-userdropdown-link")
	List<WebElement> dropdownlist;
	By dropdownlistBy=By.cssSelector(".oxd-icon bi-caret-down-fill oxd-userdropdown-icon");
	@FindBy(xpath = "//a[normalize-space()='About']")
	WebElement About;
	@FindBy(css = ".oxd-text.oxd-text--h6.orangehrm-main-title")
	WebElement Abouttitle;
	@FindBy(xpath = "//p[normalize-space()='OrangeHRM']")
	WebElement companyname;
	@FindBy(css = ".oxd-dialog-close-button-position")
	WebElement closeButtonOnAboutPopup;

	public void clickOnTheAbout() throws InterruptedException
	{
		waitForWebElementToAppear(About);
		About.click();


	}
	public void detailsAfterClickOnAbout()
	{

		if (Abouttitle.isDisplayed()) {
		    System.out.println("Abouttitle is displayed");
		} else {
		    System.out.println("Abouttitle is NOT displayed");
		}
	}
	public void comapnyDetialsOnAbout()
	{
		if (companyname.isDisplayed()) {
		    System.out.println("company name is displayed");
		} else {
		    System.out.println("company name is NOT displayed");
		}
	}
	public void clickOnCloseButtonPresentOnAboutPopup()
	{
		closeButtonOnAboutPopup.click();
	}
	public List<WebElement> getUserInforDropdown()
	{
		waitForElementToAppear(dropdownlistBy);
		return dropdownlist;
	}

	public WebElement getproductDropdownByName(String dropdownname)
	{
		WebElement dropdownvalue=getUserInforDropdown().stream().filter(product-> product.findElement(By.xpath("//a[normalize-space()='About']")).getText().equals(dropdownname)).findFirst().orElse(null);
		return dropdownvalue;
	}

	public void clickOnTheDropdownAbout(String dropdownname)
	{
		WebElement AboutDropDown= getproductDropdownByName(dropdownname);
		AboutDropDown.findElement(dropdownlistBy).click();
	}

}
