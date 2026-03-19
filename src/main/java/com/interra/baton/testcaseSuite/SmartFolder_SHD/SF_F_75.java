package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_75 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Virtual smart folder settings also have beeen moved yo 2 sections as Basic and Advanced.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_75");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_75(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_75 ..... ",
		
						1);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_75"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		SmartFolder.accessSmartFolder().NavigateToVirtualSmartFolderSettings("Virtual_SF_75");
		
		//Validate all the settings in Virtual Smart Folder Settings
		
		String xpath = "//span[text()='Basic Settings']";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Basic Settings header is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		xpath = "//select[@data-dojo-attach-point='editcorespertask']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Edit Core Per task settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		
		xpath = "//label[@for='retainstructureedit']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Retain Smart Folder structure settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		xpath = "//label[@for='retainstructureeditBCC']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Retain Folder hierarchy during BCC transfers settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		
		xpath = "//label[@for='performremainingactions']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Perform remaining actions, if any action fails settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		xpath = "//label[@for='atomictransfer']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Perform Atomic File Transfer (First creates a temporary file at destination) settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		
		xpath = "//label[@for='noOverwrite']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Don't overwrite the files at destination during file transfer settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		
		xpath = "//span[text()='Advanced Settings']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Advance Settings header is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		
		
		xpath = "//div[@data-dojo-attach-point='editReportNamingConvention']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Report naming convention settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		xpath = "//label[@class='toggleswitch']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Enable file operations for Supplemental Package only settings is available"
  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		// Remove this validation - BTN-40493
		
//		xpath = "//input[@data-dojo-attach-point='editparalleloperations']";
//		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
//		this.objBrowser.objTLM.addReport(
//  				" [ REPORT | Smart Folder ] :MESS :Maximum number of parallel file transfer operations settings is available"
//  						 + " .. ", 1, "EQ", elem.isDisplayed() == true? 1 : 0, 1);
		
		
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_61..... ",
						1);
		
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_75");
		
		
	}
}
