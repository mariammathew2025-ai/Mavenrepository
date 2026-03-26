package entriautomation;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Entri_automation {

	//TestNG program does not have main method
	
	private ChromeDriver driver;
	@BeforeSuite
	public void DBconnect()
	{
		System.out.println("@BeforeSuite:");
	}
	@BeforeTest
	public void BrowserSetup()
	{
		System.out.println("@BeforeTest:");
		driver = new ChromeDriver();
	
	}
	@AfterTest
	public void Browserclose()
	{
	System.out.println("@AfterTest:");
	driver.quit();
	}
	@BeforeClass
	public void FileConfig()
	{
		System.out.println("@BeforeClass:");
	
	}
	@AfterClass
	public void MemoryRelease()
	{
		System.out.println("@AfterClass:");
	}
	@AfterSuite
	public void DBdisconnect()
	{
		System.out.println("@AfterSuite:");
		
	}
	
}
