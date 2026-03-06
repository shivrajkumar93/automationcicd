package orangehrm;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import orangehrm.pageobjects.LandingPage;

public class StandAlone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String username="manda user";
		String Aboutlistdropdownmenuvalue="About";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		LandingPage landingPage= new LandingPage(driver);
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String loggedinusername= driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).getText();
		if (username.equals(loggedinusername)) {
		    System.out.println("Both username are equal");
		} else {
		    System.out.println("received username and expected username are NOT equal");
		}

		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-userdropdown-icon")));
		driver.findElement(By.cssSelector(".oxd-userdropdown-icon")).click();
		List<WebElement> userdropdownmenuoptions= driver.findElements(By.cssSelector(".oxd-userdropdown-link"));
		Boolean match = userdropdownmenuoptions.stream().anyMatch(userdropdownmenuoption->userdropdownmenuoption.getText().equalsIgnoreCase(Aboutlistdropdownmenuvalue));
		Assert.assertTrue(match);
		driver.close();
	}

}
