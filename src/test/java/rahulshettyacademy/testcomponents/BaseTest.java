package rahulshettyacademy.testcomponents;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.utilities.ConfigLoader;

public class BaseTest {
	public WebDriver driver;
	public ConfigLoader config;

	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		config = new ConfigLoader();
		String browser = (System.getProperty("browser") != null) ? System.getProperty("browser")
				: config.getProperty("browser");

		boolean headless = Boolean
				.parseBoolean((System.getProperty("headless") != null) ? System.getProperty("headless")
						: config.getProperty("headless"));
		 switch (browser.toLowerCase()) {
         case "chrome":
             ChromeOptions chromeOptions = new ChromeOptions();
             if (headless) {
                 chromeOptions.addArguments("--headless=new");
                 chromeOptions.addArguments("--window-size=1920,1080");//Prevents layout flicker during startup
             }
             driver = new ChromeDriver(chromeOptions);
             break;

         case "edge":
             EdgeOptions edgeOptions = new EdgeOptions();
             if (headless) {
                 edgeOptions.addArguments("--headless=new");
                 edgeOptions.addArguments("--window-size=1920,1080");//Prevents layout flicker during startup
             }
             driver = new EdgeDriver(edgeOptions);
             break;

         case "firefox":
             FirefoxOptions firefoxOptions = new FirefoxOptions();
             if (headless) {
                 firefoxOptions.addArguments("--headless");
             }
             driver = new FirefoxDriver(firefoxOptions);
             break;

         default:
             throw new RuntimeException("Browser not supported: " + browser);
     }

     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     // ⚠️ Maximize doesn't work in headless
     if (headless) {
    	    driver.manage().window().setSize(new Dimension(1920, 1080));
    	} else {
    	    driver.manage().window().maximize();
    	}

     driver.get(config.getProperty("url"));
 }
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public String getScreenshot(String testCaseName) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");

		FileUtils.copyFile(source, file);

		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}
	
	//used in cucumber
	public LandingPage launchApplication() {
		setUp();
		return new LandingPage(driver);
	}

}
