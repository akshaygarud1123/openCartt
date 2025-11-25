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

public class Basetest {
	 public static WebDriver driver;
	public Logger logger;
	public Properties p;
	@SuppressWarnings("deprecation")
	@BeforeClass(groups= {"sanity","regression","Master","dataDriven"})
	@Parameters({"browser","os"})
	public void setup(String br, String os) throws InterruptedException, IOException {
		 //loading configure property file
		FileReader file =new FileReader("./src//main//resources//config.properties");
		p=new Properties();
		p.load(file);
		 logger = LogManager.getLogger(this.getClass());
		
		 // selenium grid conceot creating hub and verious os and browser
		 if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			 DesiredCapabilities capabilitiies=new DesiredCapabilities();
			 //for os
			 if (os.equalsIgnoreCase("window")) {
				 capabilitiies.setPlatform(Platform.WIN11);	
				 
			}else if (os.equalsIgnoreCase("mac")) {
				capabilitiies.setPlatform(Platform.MAC);
				
			}else {
				System.out.println("no matching found");
				return;
			}
			//browser
			 switch (br.toLowerCase()) {
			case "chrome": capabilitiies.setBrowserName("crome");break;
			case "edge": capabilitiies.setBrowserName("MicrosoftEdge");break;
			default:System.out.println("no browser matching is found");	
			}
			 driver=new RemoteWebDriver(new URL("http://localhost:4444"),capabilitiies);
		}
		 
		 if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
			
		 switch (br.toLowerCase() ) {
		case "chrome": driver=new ChromeDriver();break;
		case "edge": driver=new EdgeDriver();break;
		case "firefox": driver=new FirefoxDriver();break;

		default:System.out.println("invalid browser");return;
		}
		 }
	//	 driver=new ChromeDriver();
	 driver.manage().deleteAllCookies();
		driver.get(p.getProperty("appURL"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		Thread.sleep(5);
	}
	@AfterClass(groups= {"sanity","regression","Master","dataDriven"})
	public void tearDown() {
		driver.quit();
	} 

	public String rendomsring() {
		@SuppressWarnings("deprecation")
		String genaretedstring=RandomStringUtils.randomAlphabetic(5);
		return  genaretedstring;
		}
		public String randomeNumber() {
			@SuppressWarnings("deprecation")
			String generetedNumber=RandomStringUtils.randomNumeric(5); 
			return generetedNumber;
		}
		public String rendomeALphaNum(){
			@SuppressWarnings("deprecation")
			String genaretedstring=RandomStringUtils.randomAlphabetic(3);
			@SuppressWarnings("deprecation")
			String generetedNumber=RandomStringUtils.randomNumeric(5);
			return (genaretedstring+generetedNumber);
		}
		public String captureScreen(String tname) throws IOException {
// this methid is created for fail test cases and this was created in extend report manager
			String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
					
			TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
			File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
			
			String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
			File targetFile=new File(targetFilePath);
			
			sourceFile.renameTo(targetFile);
				
			return targetFilePath;

		}
		

}
