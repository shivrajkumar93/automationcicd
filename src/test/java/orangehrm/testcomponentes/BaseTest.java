package orangehrm.testcomponentes;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import orangehrm.pageobjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingpage;
	public WebDriver initializeDriver() throws IOException
	{
		//properties class
		Properties prop=new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\orangehrm\\resources\\GlobalData.properties");
		prop.load(fis);
		String browsername=System.getProperty("browser")!=null? System.getProperty("browser"):prop.getProperty("browser");
		//String browsername=prop.getProperty("Browser");
		if(browsername.contains("chrome"))
		{
		ChromeOptions options = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
		if(browsername.contains("headless"))
		{
		options.addArguments("headless");
		driver.manage().window().setSize(new Dimension(1440, 900));//optional for full screen
		}
		driver = new ChromeDriver(options);

		}
		else if (browsername.equalsIgnoreCase("firefox"))
		{
			//firefox
			 WebDriverManager.firefoxdriver().setup();
			    driver = new FirefoxDriver();
		}
		else if (browsername.equalsIgnoreCase("edge"))
		{
			//System.setProperty("webdriver.edge.driver", "edge.exe");
			//driver = new EdgeDriver();
			WebDriverManager.edgedriver().setup();
		    driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException
	{
		driver=initializeDriver();
		landingpage= new LandingPage(driver);
		landingpage.goTo();
		return landingpage;

	}
	@AfterMethod(alwaysRun = true)
	public void tearDown() throws IOException
	{
		//driver=initializeDriver();
		if (driver != null) {
		    driver.quit();
		}

	}
	public List<HashMap<String, String>> getJsonDataTOMap(String filePath) throws IOException
	{
		//read json to string

		String JsonContent =FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
		//String to hashmap- jackson databind depenpency is required
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(JsonContent,new TypeReference<List<HashMap<String, String>>>(){
		});

		return data;

	}
	public String getScreenshot(String TestCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source= ts.getScreenshotAs(OutputType.FILE);
		File file= new File(System.getProperty("user.dir")+"\\src\\test\\java\\Screenshot//report//"+TestCaseName+ ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"\\src\\test\\java\\Screenshot//report//"+TestCaseName+ ".png";
	}

	//extend Reports

}
