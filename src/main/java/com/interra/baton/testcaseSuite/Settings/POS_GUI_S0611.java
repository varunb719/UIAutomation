package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.w3c.dom.Document;

import com.google.api.services.storage.model.Folder;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.XmlUtils;

import io.restassured.response.Response;

public class POS_GUI_S0611 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if any quality check is configured in Email template and if same is enabled in test plan with severity as Warning then Alert Email should display status of Configured quality check properly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0611");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0611(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0611 ..... ",

				1);
		
		String emailAlertTemplate = "POS_GUI_S0611";
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", emailAlertTemplate);
		
		Testplan.accessTestplan().openTestplan(emailAlertTemplate);	
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");		
		TestplanNew.accessTestplanNew().setCheckForFeature("Freeze Frames");
		
		WebElement ipfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Freeze Frame persists");
		WebUtilityNew.accessWebUtilityNew().setElementText(ipfield, "2");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Freeze Frame persists", 2);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("frame(s)");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as", 1);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Warning");	
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("New Template",
				emailAlertTemplate, "copy", null);

//		Navigator.navigateTo("E-mail Alert Templates");
		
		Navigator.navigateToURLPath(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().split("#")[0].toString()+"#Planner/Alerts/EmailAlertTemplates");
		
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility()
				.clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(emailAlertTemplate));
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));

		// switch to iframe
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("emailBody_iframe"));

		// locate editor
		WebElement editorBody = wait.until(ExpectedConditions.elementToBeClickable(By.id("dijitEditorBody")));

		// enter text
		editorBody.click();
		editorBody.sendKeys("The Result of Freeze Frames Errors are :");

		// exit iframe
		this.objBrowser.getDriverInstance().switchTo().defaultContent();

		WebElement button = this.objBrowser.getDriverInstance()
				.findElement(By.xpath("//span[@title='Insert custom information']"));
		button.click();

		WebElement menuItem = this.objBrowser.getDriverInstance()
				.findElement(By.xpath("//td[normalize-space()='Task Information']"));
		menuItem.click();

//        	WebDriver driver = new ChromeDriver();

		WebElement menuItemInner = this.objBrowser.getDriverInstance().findElement(By.id("videoqualityChecks"));
		menuItemInner.click();
		
		WebElement menuItemInnerFFrames = this.objBrowser.getDriverInstance().findElement(By.id("VideoQuality.Freeze Frames.status"));
		TLM.accessTLM().addReport("[REPORT | Testcase] : Selected Freeze Frames on th Mail Body", 1, "EQ", WebUtility.accessWebUtility().clickElement(menuItemInnerFFrames), 1);
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");

		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);

		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name",emailAlertTemplate);
		alertInfo.put("When","File is verified with Errors");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template",emailAlertTemplate);
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/BatonDemoStreams/People/Demo1_color_blackb_blackf-freeze-silence-tone/People_color-blackb-blackf-freeze-silence-tone.mxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", emailAlertTemplate);
        taskMap.put("needed_cores", "1");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);

		try {

			if (data.get("Subject").trim().equals("File is verified with Errors"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Exception occurred while reading Mail", 1, "EQ", 0, 1);
		}

		String htmlBody = data.get("Message");
		String plainText = Jsoup.parse(htmlBody).text();

		TLM.accessTLM().addReport(
				"[REPORT | Testcase] : Freeze Frame Error status is correctly displayed in the Mail Body", 1, "EQ",
				plainText.contains("The Result of Freeze Frames Errors are :Warning") ? 1 : 0, 1);
		
		
		 try {
			 
			 
			 
			 RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "xml");
	            String fileName = new File(Path).getName() + ".xml";
	            String folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";

	            File xmlpath = new File(folderName + File.separator + fileName);
	            Map<String, String> map_syp_des = XmlUtils.getSynopsisDescriptionMap(xmlpath);
	            
	            
	            String error = map_syp_des.get("Freeze Frame Sequence detected.");
	            TLM.accessTLM().addReport("[POS_GUI_S0611] The Error is also available in XML " + fileName,
	                    1, "EQ", error.contains("Freeze Frame Sequence detected") && error.contains("Specified criteria: Report as Warning if 'Freeze Frame persists'  more than 2 frames") ? 1 : 0, 1);
	            
	        } catch (Exception e) {
	            TLM.accessTLM().addReport("[POS_GUI_S0611] Exception validating XML for "
	                    + new File(Path).getName() + " : " + e.getMessage(), 1, "EX", 0, 1);
	        }
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0611 ..... ", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0611");
		RestApiCaller.accessRestApiCaller().deleteListOfEmailTemplate(array, null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		try{
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_S0611");
		
	}
}
