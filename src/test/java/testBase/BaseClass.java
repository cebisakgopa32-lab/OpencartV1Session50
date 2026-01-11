package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	
	public Logger logger;//Log4j
	public Properties p;
@BeforeClass(groups= {"Sanity","Regression","Master"})
@Parameters({"os","browser"})

	public void setUp(String os, String br) throws IOException
	{
	
	//Loading config.properties file
	FileReader file = new FileReader("./src//test//resources//config.properties");
	p=new Properties();
	p.load(file);
	
	    logger=LogManager.getLogger(this.getClass());//Log4j
	    
	    //os setup for selenium grid set up after confi.properties
	    
	    if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
	    {
	    	DesiredCapabilities capabilities = new DesiredCapabilities();	    	
	    	//os 
	    	if(os.equalsIgnoreCase("windows"))
	    	{
	    	capabilities.setPlatform(Platform.WIN11);
	    } else if(os.equalsIgnoreCase("linux"))
	    	{
	    	capabilities.setPlatform(Platform.LINUX);
	    } 
	    	else
	    {
	    	System.out.println(" No matching os");
	    	return;
	    }
	    
	    	//browser setup for selenium grid set up after confi.properties
	    	switch(br.toLowerCase())
			{
			case "chrome":capabilities.setBrowserName("chrome"); break; 
			case"edge":capabilities.setBrowserName("MicrosoftEdge"); break;		
			default:System.out.println("Invalid browser name..."); return;
			}
	    	driver=new RemoteWebDriver(new URL("http://10.0.0.109:4444/wd/hub"),capabilities);
	    }
	    	
	    	//browser setup for selenium local set up after confi.properties
	    
	   if(p.getProperty("execution_env").equalsIgnoreCase("local"))
	    {
	    	switch(br.toLowerCase())
			{
			case "chrome":driver = new ChromeDriver(); break; 
			case"edge":driver = new EdgeDriver(); break;
			case"firefox":driver = new FirefoxDriver(); break;
			default:System.out.println("Invalid browser name..."); return;
			}
	    }
	    	
		    	
	  	 
	      
			
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL")); //reading url from properties
		driver.manage().window().maximize();
		

	}

@AfterClass
public void tearDown()
{
	driver.quit();
}

public String randomeDataString()
{
	String generatedstring=RandomStringUtils.randomAlphabetic(8);
	return generatedstring; 	
}
	
public String randomeDataNumber()
{
	String generatednumber=RandomStringUtils.randomNumeric(7);
	return generatednumber; 
}

public String randomeAlphaNumeric()
{
	String generatedstring=RandomStringUtils.randomAlphabetic(3);
	String generatednumber=RandomStringUtils.randomNumeric(3);
	return (generatedstring+"@"+generatednumber); 
}

public String captureScreen(String tname) throws IOException
{
	String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	
	TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
	File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
	
	String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+ tname + "_" + timeStamp + ".png";
	File targetFile=new File(targetFilePath);
	
	
	sourceFile.renameTo(targetFile);
	return targetFilePath;
}

}
