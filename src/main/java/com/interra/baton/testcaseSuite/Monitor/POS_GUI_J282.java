package com.interra.baton.testcaseSuite.Monitor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J282 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that logging should be done in z3.log  when task is canceled manually from administrative actions when user is logged in with planner credentials.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J282");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J282(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J282.", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Change the priority of Checker Server.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Login with user (planner).
		 */
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(1);
		
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/**
		 * Schedule a File.
		 */
		Navigator.navigateTo("TASKS");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+"AAC"+File.separator+"GeneratedStreams"+File.separator+"AACSSR22050"+File.separator+"cow2.aac", "Video Test Plan", "null");
		/**
		 * Navigate to Tasks in Queue Page. 
		 */
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
//		Navigator.navigateTo("Tasks in Queue");
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on checkbox before file.
		 */
		WebElement element = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("cow2.aac");
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on Checkbox before file successfully. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(element), 1);
		if(!element.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Clicking on Checkbox before file once again to get selected. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(element), 1);
		}
		/**
		 * Click on cancel Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("action") && elem.getAttribute("action").contains("cancel") && null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("cancelbtn") && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Cancel")) ){
				TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Cancel Button successfully. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("okButton") && null != elem.getAttribute("value") && elem.getAttribute("value").contains("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1 , "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
		}else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup not found. Testcase execution Terminated.", 1, "EQ", (popup!= null)?1:0,1);
			return;
		}

		/**
		 * Look into the Z3 logs.
		 */
		int flag = 0;
		try {
//			File file1 = new File("C:\\batonSites\\VerificationManager\\log\\z3.log");
			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\baton.log");
			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
//				if (stt != null && stt.contains("cancelled")) {
				if (stt != null && stt.contains("TaskCancelled")) {
					str.add(stt);
				}
			}
			for (int i = 0; i < str.size(); i++) {
				if (str.get(i).contains("cow2.aac") ||  str.get(i).contains("TaskCancelled")) {
					flag = 1;
				}
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Proper reporting is done for cancelled task in z3 logs.",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J282", 1);
		/**
		 * Login again as admin
		 */
		Home.accessHome().batonLogin("admin", "admin", 1);
		/**
		 * Setup local checker server back to primary.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable2 = new HashMap<String, String>();
		variable2.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable2);
		/**
		 * Delete all the tasks.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}