package rahulshettyacademy.testcomponents;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.apache.commons.io.FileUtils;

import rahulshettyacademy.utilities.ConfigLoader;

public class BaseTest {
	    public WebDriver driver;
	    public  ConfigLoader config;

	    @BeforeMethod(alwaysRun = true)
	    public void setUp() {
	        config = new ConfigLoader();
	        String browser = config.getProperty("browser");

	        switch (browser.toLowerCase()) {
	            case "chrome":
	                driver = new ChromeDriver();
	                break;
	            case "edge":
	                driver = new EdgeDriver();
	                break;
	            case "firefox":
	                driver = new FirefoxDriver();
	                break;
	            default:
	                throw new RuntimeException("Browser not supported: " + browser);
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
	    
}
