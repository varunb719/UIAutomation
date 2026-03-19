package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F480 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify saving http alert alongwith other message otipns-tcp,udp,email for smart folder alert when http listner is accessible after validating it.>");
		attributeMap.put("JIRA_ID", "BTN-36141");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F480");
		attributeMap.put("SVN_REVISION", "95667");
	}

	public POS_GUI_F480 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F480.",1);
		/** Delete Alerts. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
	//	SuiteUtility.accessSuiteUtility().killPythonProcess();
		/**Start Listeners**/
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		Browser.getBrowserInstance().delay(3);
		/**Register Smart Folder**/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_F480");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "CopyPREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		/***Navigate to Smart Folders**/
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Click on Smart Folder to add the Filter**/
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		SmartFolder.accessSmartFolder().openSmartFolderFilter("CopyPREQC");
		Browser.getBrowserInstance().delay(5);
		/**Click on Edit Button***/
		for (WebElement element : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("editFilterButton")) {
				TLM.accessTLM().addReport( "[ REPORT | Testcase ] : Clicking done on the  Edit button Before Adding all the condition by the User." ,1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Select Event**/
		for (WebElement element : ElementParser.accessParser().getListOfElements("option",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (element.getText().equals("Task is completed")) {
				TLM.accessTLM().addReport( "[ REPORT | Testcase ] : Clicking done on the Event Dropdown." ,1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on configure Button**/
		for (WebElement element : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").contains("configureBtn")) {
				TLM.accessTLM().addReport( "[ REPORT | Testcase ] : Clicking done on the Configure Button." ,1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Now fetch the popup elements.**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String localIP =SuiteUtility.accessSuiteUtility().getSystemIP();
		if(popup!= null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Exists for Creating Alerts.", 1);
			WebElement inputbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Send an HTTP Alert:");
			if(inputbox!= null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable Alert. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputbox), 1);
				inputbox.clear();				
				Browser.getBrowserInstance().delay(3);
				inputbox.sendKeys("http://"+localIP+":8088");
				Browser.getBrowserInstance().delay(3);
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("tcpaddresstext")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on TCP Address Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys(localIP);
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("tcpporttext")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on TCP port Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys("1729");
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("udpaddresstext")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on UDP address Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys(localIP);
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("udpporttext")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on UDP port Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys("1234");
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("inputBox") && elem.getAttribute("placeholder").contains("To List")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Email field.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
					elem.sendKeys(Values.get("User"));
					break;
				}
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("option", popup)) {
				if(elem.getText().equals("New Template")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on New Template Template. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			/***Now click on OK Button on popup**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("value").contains("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on OK Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
		}else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not found. ", 1);
		}
		/**Verify that the Alert is created***/
		for (WebElement element : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("updateFilterButton")) {
				TLM.accessTLM().addReport( "[ REPORT | Testcase ] : Clicking done on the  Save button after Adding all the condition by the User." ,1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MXFStreams"+File.separator+"2232.mxf",path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.size() == 1 && list.contains("2232.mxf")){
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{if(data.get("Subject").trim().equals("taskCompleted"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		if(data.get("Attachment(s)").contains("2232"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct null ." + data ,1,"EQ",0, 1);}
		
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP"); 
			if(http.get("eventName").equals("taskCompleted") && http.get("mediaFilePath").contains("2232.mxf")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");  
			if(tcp.get("eventName").equals("taskCompleted") && tcp.get("mediaFilePath").contains("2232.mxf")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.get("eventName").equals("taskCompleted") && udp.get("mediaFilePath").contains("2232.mxf")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F480.", 1);
		/***  Delete Task.  ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/*** Kill TCP, UDP, HTTP Listner ***/
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		SuiteUtility.accessSuiteUtility().killPythonProcess();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_F480");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/** Delete Alerts. */
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		}
	}
