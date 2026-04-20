package com.crm.clientmanagamentsystem.genericlibrary;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Seleniumutility {
public WebDriver LaunchChrombrowser(WebDriver driver) {
	return new ChromeDriver();
}
public void maximizebrowser(WebDriver driver) {
	driver.manage().window().maximize();
}
public void implicitilywait(WebDriver driver) {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
public void navtoapp(WebDriver driver,	String url) {
	driver.get(url);
}
public void mousehover(WebDriver driver,WebElement address) {
	Actions a = new Actions(driver);
	a.moveToElement(address).perform();
	}
public void closeBrowser(WebDriver driver) {
	driver.quit();
}
public void handledropdownByvisibleText(WebElement address , String text) {
	Select s = new Select(address);
	s.selectByVisibleText(text);
	}
}
