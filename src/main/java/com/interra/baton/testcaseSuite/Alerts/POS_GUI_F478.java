package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F478 {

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
		attributeMap.put("SCENARIO", "<Verify saving http alert for virtual smart folder alert when http listner is not accessible after validating it and then start listner and generate alert.>");
		attributeMap.put("JIRA_ID", "BTN-36141");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F478");
		attributeMap.put("SVN_REVISION", "95667");
	}

	public POS_GUI_F478 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F478.",1);
		/** Delete Alerts. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**Register Smart Folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		/*** Adding the Pre QC condition  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();


		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF"});
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name",new String[]{"PREQC"} );
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		/***Navigate to Smart Folders**/
		Navigator.navigateTo("Virtual Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Click on Smart Folder to add the Filter**/
		SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF");
		SmartFolder.accessSmartFolder().openSmartFolderFilter("PREQC");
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
		if(popup!= null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Exists for Creating Alerts.", 1);
			WebElement inputbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Send an HTTP Alert:");
			if(inputbox!= null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable Alert. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputbox), 1);
				Browser.getBrowserInstance().delay(2);
				inputbox.clear();
				String localIP =SuiteUtility.accessSuiteUtility().getSystemIP();
				Browser.getBrowserInstance().delay(3);
				inputbox.sendKeys("http://"+localIP+":8088");
				Browser.getBrowserInstance().delay(3);
				/***Now Click on Validate to get toaster message***/
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
					if(null!= elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("data-dojo-attach-point").contains("validateHTTP")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Validate Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
					}
				}
				Browser.getBrowserInstance().delay(1);
				int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("HTTP Address is not accessible");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster Message received. ", 1, "EQ", toaster, 1);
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
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Filter updated successfully");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster Message received. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F478.", 1);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete Alerts. */
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF");
		} catch (Exception e) {

		}
		}
	}
