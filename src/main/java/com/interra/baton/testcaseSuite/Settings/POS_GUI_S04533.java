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

public class POS_GUI_S04533 {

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
				.put("SCENARIO", "Verify that, if an Email template associated with a Test Plan Alert is deleted, a warning is shown before deleting, the deleted template is not listed in the options, and an Email is sent to the user, intimating the same");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0532");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_S04533(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0532 ..... ",
		
						1);
		
		
		
		
		String emailAlertTemplate = "POS_GUI_S0532";
		RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("New Template",emailAlertTemplate,"copy",null);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
//		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		
		
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name",emailAlertTemplate);
		alertInfo.put("Test Plan","Global Test Plan");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template",emailAlertTemplate);
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		
		
		Navigator.navigateTo("E-mail Alert Templates");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement elemCheckBox =  SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(emailAlertTemplate);
		
		SuiteUtility.accessSuiteUtility().setCheckBox(elemCheckBox, 1);
		
		
		WebUtility.accessWebUtility().selectFormButton(null, "Delete");
		
		WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));
		
		WebElement titleElement = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[text()='Delete Email Alert Template']")
		    )
		);

		TLM.accessTLM().addReport("[REPORT | Testcase] : The Title of the Message Box is correct.",1,"EQ",titleElement.isDisplayed()?1:0, 1);
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Delete Email Alert Template");
		String text = popup.getText();
		TLM.accessTLM().addReport("[REPORT | Testcase] : The Message in the Box is correct as expected.",1,"EQ",text.contains("The selected template might be in use.") && text.contains("Are you sure, you want to delete a Template ?")?1:0, 1);
		
		WebElement okButton = wait.until(
			    ExpectedConditions.elementToBeClickable(
			        By.xpath("//div[contains(@class,'dijitDialog')]//span[normalize-space()='OK']")
			    )
			);
			TLM.accessTLM().addReport("[REPORT | Testcase] : Clicked on OK Button",1,"EQ",WebUtility.accessWebUtility().clickElement(okButton)==1?1:0, 1);
		
        
			
			
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        Browser.getBrowserInstance().delay(2);
        
        Alerts.accessAlerts().gotoAlertsPage();
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        Browser.getBrowserInstance().delay(2);
        WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(emailAlertTemplate));
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        
        String xpath_unavailable = "//span[normalize-space()='--- Template Unavailable ---']";
        WebElement textavailable = this.objBrowser.getDriverInstance().findElement(By.xpath(xpath_unavailable));
        
        TLM.accessTLM().addReport("[REPORT | Testcase] : Template Unavilable is displayed Properly in the Alert",1,"EQ",textavailable.isDisplayed()?1:0, 1);
        
        
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		 
    data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
   
    try{
   
    if(data.get("Subject").trim().equals("Alert from BATON for CSM_MultitaskingKids.mpg"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
    }
    catch(Exception e){
    	TLM.accessTLM().addReport("[REPORT | Testcase] : Excpetion occurred while reading Mail",1,"EQ",0, 1);
    }
    
    String htmlBody = data.get("Message");
	String plainText = Jsoup.parse(htmlBody).text();
	int counter=0;
	if(plainText.contains("Hello User, The e-mail template associated with the POS_GUI_S0532 has been deleted. Please restore or add a new e-mail template. You are requested to then set the POS_GUI_S0532 with the new e-mail template. Regards, Admin"))
		counter++;
	
	TLM.accessTLM().addReport("[REPORT | Testcase] : The Expected Mail is coming when Email Alert Template is deleted.",1,"EQ",counter==1?1:0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0532 ..... ",
						1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0532");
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
