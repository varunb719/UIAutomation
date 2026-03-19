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

public class POS_GUI_S0535 {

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
				"Verify that, if an Email template associated with a post QC filter is deleted, a warning is shown before deleting, the deleted template is not listed in the options, and an Email is sent to the user, intimating the same");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0535");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0535(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0535 ..... ", 1);

		String emailAlertTemplate = "POS_GUI_S0535";
		RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("New Template", emailAlertTemplate, "copy", null);
		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
//		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String copyReport= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		SuiteUtility.accessSuiteUtility().filecopy(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg",
				path);
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		 TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Global Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"PostName"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy Report", new String[]{"PDF",copyReport,"Detailed Report"});
		   outermap.put("Perform this action", inneMap2);
		  
		 
		   TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
			TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
			inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
			inneMap4.put("E-mail Template:", new String[]{emailAlertTemplate});
		  	outermap1.put("Report is copied", inneMap4);
		  SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");

		Navigator.navigateTo("E-mail Alert Templates");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement elemCheckBox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(emailAlertTemplate);

		SuiteUtility.accessSuiteUtility().setCheckBox(elemCheckBox, 1);

		WebUtility.accessWebUtility().selectFormButton(null, "Delete");

		WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));

		WebElement titleElement = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//span[text()='Delete Email Alert Template']")));

		TLM.accessTLM().addReport("[REPORT | Testcase] : The Title of the Message Box is correct.", 1, "EQ",
				titleElement.isDisplayed() ? 1 : 0, 1);

		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Delete Email Alert Template");
		String text = popup.getText();
		TLM.accessTLM().addReport("[REPORT | Testcase] : The Message in the Box is correct as expected.", 1, "EQ",
				text.contains("The selected template might be in use.")
						&& text.contains("Are you sure, you want to delete a Template ?") ? 1 : 0,
				1);

		WebElement okButton = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[contains(@class,'dijitDialog')]//span[normalize-space()='OK']")));
		TLM.accessTLM().addReport("[REPORT | Testcase] : Clicked on OK Button", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(okButton) == 1 ? 1 : 0, 1);

		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);

		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SmartFolder.accessSmartFolder().openSmartFolderFilter("PostName");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Configure");
		
		Browser.getBrowserInstance().delay(2);
		String xpath_unavailable = "//option[normalize-space()='--- Template Unavailable ---']";
		WebElement textavailable = this.objBrowser.getDriverInstance().findElement(By.xpath(xpath_unavailable));

		TLM.accessTLM().addReport("[REPORT | Testcase] : Template Unavilable is displayed Properly in the Alerts of Smart Folder.", 1,
				"EQ", textavailable.isDisplayed() ? 1 : 0, 1);
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");

		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("CSM_MultitaskingKids.mpg")) {
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...." + list, 1, "EQ", 0, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(30);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);

		try {

			if (data.get("Subject").trim().equals("Alert from BATON for CSM_MultitaskingKids.mpg"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Excpetion occurred while reading Mail", 1, "EQ", 0, 1);
		}

		String htmlBody = data.get("Message");
		String plainText = Jsoup.parse(htmlBody).text();
		int counter = 0;
		if (plainText.contains(
				"Hello User, The e-mail template associated with the smart folder has been deleted. Please restore or add a new e-mail template. You are requested to then set the smart folder with the new e-mail template. Regards, Admin"))
			counter++;

		TLM.accessTLM().addReport(
				"[REPORT | Testcase] : The Expected Mail is coming when Email Alert Template is deleted from Smart Folder POSTQC Alert.", 1, "EQ",
				counter == 1 ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0535 ..... ",
				1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0535");
		RestApiCaller.accessRestApiCaller().deleteListOfEmailTemplate(array, null);

		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}catch(Exception e){
				
			}
	}
}
