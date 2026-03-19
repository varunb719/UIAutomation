package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.api.services.storage.model.Folder;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class POS_GUI_F227 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO", "Verify that Baton shows error message if user put invalid email ID in “From” and “Reply To” field of E-mail Template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F227");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_F227(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F227 ..... ",
		
						1);
		
		
		
		String emailAlertTemplate = "POS_GUI_F227";
		RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("Detailed Alert E-mail",emailAlertTemplate,"copy",null);
		
        
        Navigator.navigateTo("E-mail Alert Templates");
        
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        Browser.getBrowserInstance().delay(2);
        WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(emailAlertTemplate));
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        
        WebUtility.accessWebUtility().selectFormButton(null, "Edit");
        
        
        String xpathFromLabel = "//span[text()='From']";
        
        
        
        
        WebElement fromInput = this.objBrowser.getDriverInstance().findElement(By.name("fromId"));
        fromInput.clear();
        fromInput.sendKeys("test.com");
        Browser.getBrowserInstance().delay(1);
        
        WebElement fromlabel =  this.objBrowser.getDriverInstance().findElement(By.xpath(xpathFromLabel));
        fromlabel.click();
        Browser.getBrowserInstance().delay(1);
        fromInput.click();
        Browser.getBrowserInstance().delay(1);
//        fromInput.sendKeys(Keys.TAB);
        
//        WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));
//        WebElement tooltip = this.objBrowser.getDriverInstance().findElement(By.xpath("//div[text()='Invalid E-mail Address']"));
//        Boolean output = tooltip.isDisplayed();

        WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));
		        
        WebElement tooltip = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'dijitTooltipContents') " +
                         "and contains(text(),'Invalid E-mail Address')]")
            )
        );

        String tooltipText = tooltip.getText().trim();
        System.out.println("Tooltip Text: " + tooltipText);

//        Assert.assertEquals(tooltipText, "Invalid E-mail Address");

        
        TLM.accessTLM().addReport("[REPORT | Testcase] : Correct tool tip displays on entering wrong email ID in From Input field",1,"EQ",tooltipText.equals("Invalid E-mail Address")?1:0, 1);
        fromInput.clear();
        
        fromInput = this.objBrowser.getDriverInstance().findElement(By.name("replyToId"));
        fromInput.clear();
        fromInput.sendKeys("test.com");
        Browser.getBrowserInstance().delay(1);
        String xpathToLabel = "//span[text()='Reply To']";
        WebElement tolabel =  this.objBrowser.getDriverInstance().findElement(By.xpath(xpathToLabel));
        tolabel.click();
        Browser.getBrowserInstance().delay(1);
        fromInput.click();
        Browser.getBrowserInstance().delay(1);
        
        
        wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));
        
        tooltip = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'dijitTooltipContents') " +
                             "and contains(text(),'Invalid E-mail Address')]")
                )
            );

            tooltipText = tooltip.getText().trim();
            System.out.println("Tooltip Text: " + tooltipText);

        tooltipText = tooltip.getText();
        
        TLM.accessTLM().addReport("[REPORT | Testcase] : Correct tool tip displays on entering wrong email ID in Reply To Input field",1,"EQ",tooltipText.trim().equals("Invalid E-mail Address")?1:0, 1);
        fromInput.clear();
	
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F227 ..... ",
						1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("POS_GUI_F227");
		RestApiCaller.accessRestApiCaller().deleteListOfEmailTemplate(array, null);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);	
		/**  Delete Alerts.*/
		try{
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
