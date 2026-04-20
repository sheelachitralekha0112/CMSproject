package com.crm.clientmanagamentsystem.genericlibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepository.Homepage;
import ObjectRepository.LoginPage;



public class Baseclass {
	public WebDriver driver;
	Seleniumutility sutil;
	
	FileUtils f = new FileUtils();
	
	
	@BeforeSuite
	public void connectingwithdatabase() {
    Reporter.log("database is connected",true);
	}
	
	
	@BeforeTest
	public void launchBrowser() throws IOException {
	 sutil = new Seleniumutility();
		driver= sutil.LaunchChrombrowser(driver);
		sutil.maximizebrowser(driver);
		sutil.implicitilywait(driver);
		 String URL = f.readDatafromproporty("url");
		 sutil.navtoapp( driver, URL);
		Reporter.log("browser launched successfully",true);
	}
	
	
	@BeforeMethod
	public void logintoCMS() throws IOException {
		LoginPage lp = new LoginPage(driver);
		String un = f.readDatafromproporty("username");
		String pw = f.readDatafromproporty("password");
		lp.logintoCMS(driver, un, pw);
	//	lp.getlgbtn().click();
	}
	
	@AfterMethod
	public void logoutFromCMS() {
		Homepage hp = new Homepage(driver);
		WebElement element = hp.getProfile();
		sutil.mousehover(driver,element);
		hp.getSignoutlink().click();
		Reporter.log("logged out successfully",true);
	}
	@AfterTest
	public void closeBrowser() {
		sutil.closeBrowser(driver);
		Reporter.log("browser closed successfully",true);
	}
	@AfterSuite
	public void disconnectingWithDatabase() {
		Reporter.log("database disconnected sucessfully",true);
	}
	
	
	protected WebDriver getdriver() {
		return driver;
		
	}
}
