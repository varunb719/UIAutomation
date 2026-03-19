package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J201 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that User Names are Displayed properly if Title of User is in Unicode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J201, POS_GUI_J204");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J201(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J201", 1);
		
		usermap = new TreeMap<String, String>();
		usermap.put("Name *", "POS_GUI_J201_�����");
		usermap.put("Login ID *", "POS_GUI_J201");
		usermap.put("Password *", "POS_GUI_J201");
		usermap.put("Confirm Password *", "POS_GUI_J201");
		Accounts.accessAccounts().registerUser(usermap, 1);
		
		Browser.getBrowserInstance().delay(10);
		
		HashMap <String, String> LoginID2 = new HashMap <String, String>();
		LoginID2.put("Login ID", "POS_GUI_J201");
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Role);
		data.put("Login ID", LoginID2);
		Accounts.accessAccounts().editUserAccount(data, "Save");

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("User");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(3);

		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_J201", "POS_GUI_J201", 1);
		Browser.getBrowserInstance().delay(3);

		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/13033b03.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Browser.getBrowserInstance().delay(3);

		// To get the list of the task and user
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");

		Map<String, String> map = new HashMap<String, String>();
		String key = null;
		String val = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")) {
				key = elm.getText();
			}
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-User")) {
				val = elm.getText();
			}
			if (null != key && null != val) {
				map.put(key, val);
			}
		}

		System.out.println("MAP GOT IS " + map);
		
		int flag = 0;
		
	  //if(map.get("13033b03.mp3").contains("POS_GUI_J201_ï¿½ï¿½ï¿½ï¿½ï¿½")){
		if(map.get("13033b03.mp3").contains("POS_GUI_J201_�����")){
		//	AP GOT IS {Main Hoon Don.mp3=User, Err_Omkara.mp3=Administrator, 13033b03.mp3=POS_GUI_J201_ï¿½ï¿½ï¿½ï¿½}
			// [ REPORT | POS_GUI_J201 ] : User Names are Displayed properly if Title of User is in Unicode .......... [STATUS : FAIL]

			flag = 1;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J201 ] : User Names are Displayed properly if Title of User is in Unicode ..........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J201.", 1);
		
//		String[] account = { usermap.get("Name *") };
//		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
//		
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try {
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
	}
}