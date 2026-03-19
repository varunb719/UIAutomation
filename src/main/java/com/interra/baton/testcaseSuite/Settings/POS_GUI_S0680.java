package com.interra.baton.testcaseSuite.Settings;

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

public class POS_GUI_S0680 {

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
				.put("SCENARIO", "Verify that summary is displaying at top in task email alerts on enabling Start of email in Placement of event summary");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0680");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_S0680(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0680 ..... ",
		
						1);
		
		
		
		String emailAlertTemplate = "POS_GUI_S0680";
		RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("Detailed Alert E-mail",emailAlertTemplate,"copy",null);
		
        
        Navigator.navigateTo("E-mail Alert Templates");
        
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        Browser.getBrowserInstance().delay(2);
        WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(emailAlertTemplate));
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        
        WebUtility.accessWebUtility().selectFormButton(null, "Edit");
        
        Browser.getBrowserInstance().delay(2);
        WebElement button = this.objBrowser.getDriverInstance().findElement(
        	    By.xpath("//span[normalize-space()='Start of e-mail']/preceding-sibling::div")
        	);
        button.click();
        
    	WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		
		
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name",emailAlertTemplate);
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template",emailAlertTemplate);
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		 
    data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
   
    String htmlBody = data.get("Message");
	String plainText = Jsoup.parse(htmlBody).text();
	
	int validationCounter = 0;

	String normalizedText = plainText.replaceAll("\\s+", " ").trim();

	String expectedEvent =
	    "Event: Task is Completed Alert Name: POS_GUI_S0680. This action performed by admin.";

	String expectedGenerated =
	    "This e-mail was generated by Baton Enterprise Edition";

	String salutation = "Hello Team";

	int eventIndex = normalizedText.indexOf(expectedEvent);
	int generatedIndex = normalizedText.indexOf(expectedGenerated);
	int salutationIndex = normalizedText.indexOf(salutation);

	/* 1. Event summary exists */
	if (eventIndex >= 0) {
	    validationCounter++;
	}

	/* 2. Generated-by line exists */
	if (generatedIndex >= 0) {
	    validationCounter++;
	}

	/* 3. Event summary is at the start (allowing small buffer) */
	if (eventIndex >= 0 && eventIndex < 50) {
	    validationCounter++;
	}

	/* 4. Generated-by appears after event summary */
	if (eventIndex >= 0 && generatedIndex > eventIndex) {
	    validationCounter++;
	}

	/* 5. Salutation appears after generated-by line */
	if (generatedIndex >= 0 && salutationIndex > generatedIndex) {
	    validationCounter++;
	}

	System.out.println("Email validation counter value: " + validationCounter);

	
	
	TLM.accessTLM().addReport("[REPORT | Testcase] : The Placement of summary Deatails comes at the start when Radio Button Start of e-mail is selected.",1,"EQ",validationCounter==5?1:0, 1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0680 ..... ",
						1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_S0680", null);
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
