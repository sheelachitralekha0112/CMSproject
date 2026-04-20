package com.crm.clientmanagamentsystem.genericlibrary;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class Listinerimplimation extends Baseclass implements ITestListener{
	ExtentReports report;
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getName();
		report.createTest(name);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Object testclass = result.getInstance();
		WebDriver driver = ((Baseclass)testclass).getdriver();
		String name = result.getName();
		JavaUtility j = new JavaUtility();
		  String DateAndTime = j.getDateAndTime("dd-MM-yyy hh-mm-ss");
		  File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 File dest = new File("./Screenshot/"+name+DateAndTime+".png");
		 try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		ExtentSparkReporter reporter = new ExtentSparkReporter("./ExtentReport/report.html");
		reporter.config().setDocumentTitle("CMS EXECUTION rEPORT");
		reporter.config().setReportName("Execution Details");
		reporter.config().setTheme(Theme.DARK);
		
	      report = new ExtentReports();
	      report.setSystemInfo("url", "http://localhost:8888/");
	      report.setSystemInfo("os", "windows");
	      report.setSystemInfo("browser", "chrome");
	      report.setSystemInfo("Test engineer", "chitralekha");
	     
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}
	

}
