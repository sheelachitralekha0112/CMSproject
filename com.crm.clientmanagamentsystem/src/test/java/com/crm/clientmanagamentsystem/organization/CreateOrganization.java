package com.crm.clientmanagamentsystem.organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.clientmanagamentsystem.genericlibrary.Baseclass;
import com.crm.clientmanagamentsystem.genericlibrary.FileUtils;
import com.crm.clientmanagamentsystem.genericlibrary.JavaUtility;
import com.crm.clientmanagamentsystem.genericlibrary.Listinerimplimation;
import com.crm.clientmanagamentsystem.genericlibrary.Seleniumutility;

import ObjectRepository.Homepage;
import ObjectRepository.OrganizationPage;
@Listeners(Listinerimplimation.class)
public class CreateOrganization extends Baseclass  {
	
    @Test
	public void create() throws EncryptedDocumentException, IOException {
    	Homepage lp = new Homepage(driver);
        lp.getOrganizations().click();
        OrganizationPage op = new OrganizationPage(driver);
        op.getPlusicon().click();
        FileUtils f = new FileUtils();
        String Organizationname = f.readDataFromExcel("TestingData", 1, 1);
        String email = f.readDataFromExcel("TestingData", 1, 2);
        WebElement address = op.getIndustrydrop();
        Seleniumutility s = new Seleniumutility();
        Assert.fail();
        s.handledropdownByvisibleText(address, "Engineering");
            String billaddress = f.readDataFromExcel("TestingData", 1, 3);
            String shipaddress = f.readDataFromExcel("TestingData", 1, 4);
            String billcity = f.readDataFromExcel("TestingData", 1, 5);
            String shipcity = f.readDataFromExcel("TestingData", 1, 6);
            String billstate = f.readDataFromExcel("TestingData", 1, 7);
            String shipstate = f.readDataFromExcel("TestingData", 1, 8);
            String billcountry = f.readDataFromExcel("TestingData", 1, 9);
            String shipcountry = f.readDataFromExcel("TestingData", 1, 10);
            String desp = f.readDataFromExcel("TestingData", 1, 11);
            JavaUtility j = new JavaUtility();
            int number = j.generateRandom(25);
           op.createorganization(driver, Organizationname, email, billaddress, shipaddress, billcity, shipcity, billcountry, shipcountry, billstate, shipstate, desp);
           op.getSavebtn().click();
	}

}
