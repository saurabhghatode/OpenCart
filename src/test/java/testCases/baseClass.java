package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class baseClass {

	public WebDriver driver;
	public Properties p; //config.properties
	
	@BeforeClass
	public void setup() throws IOException
	{
		//Loading config.properties file - 
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file); //ending of config file
		
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));  //appURL ="https://tutorialsninja.com/demo/" (Reading URL from properties File).....
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
	public String captureScreen(String testName) throws IOException {
	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + testName + ".png";
	    File target = new File(targetFilePath);
	    source.renameTo(target);
	    return targetFilePath;
	}
}
