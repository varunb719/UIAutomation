package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J303 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the Save Reports button will not appear when user log in with viewer role in Recent Tasks page, Search page or Archived Tasks page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J303");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J303(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J303.", 1);
		
		//To start 
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams//MP3";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "POS_GUI_J303");
		map.put("Login ID *", "POS_GUI_J303");
		map.put("Password *", "POS_GUI_J303");
		map.put("Confirm Password *", "POS_GUI_J303");
		Accounts.accessAccounts().registerUser(map, 1);
		
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
		
		HashMap <String, String> LoginID2 = new HashMap <String, String>();
		LoginID2.put("Login ID", "POS_GUI_J303");
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "no");
		Role.put("System Administrator", "no");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "no");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Role);
		data.put("Login ID", LoginID2);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_J303","POS_GUI_J303",1);	
		
		Browser.getBrowserInstance().delay(3);
		
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		
		//To go to the All tasks tab.
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		
		WebElement wb = elementparser.getElementObj();

		int flag = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", wb)){
			if(elm.isDisplayed() && elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))){
				flag = 1;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J303 ] : �Save Reports� button is appearing on the Recent Tasks page when the user selects more then one  finished or Completed file.T.........",
				1, "EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J303", 1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);	
		
		String [] account={"POS_GUI_J303"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}