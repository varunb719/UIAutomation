package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J371 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<POS_GUI_J371 : Verify Task tab present in 'Baton Health page'.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J371");
		attributeMap.put("SVN_REVISION", "92361");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_J371(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J371", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Make checker server as Secondary.**/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**Schedule a File such that the task remains in queue.**/
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(10);
		/**Verify the File such that other task remains in Queue too.**/
		path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "GXFStreams" + File.separator + "Profile.gxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams.clear();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Click on Health Page**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		
		// To go to the Baton Health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		int flag =0;
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Task Alerts");	
		for (String str : list) {
			if (str.contains("2 tasks are stuck in queue")) {
				flag++;
				
			}
			if(flag ==4) {
				break ;
			}
		}
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Flag is : "+flag, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Task tab present in 'Baton Health page' and correct message is shown for 2 tasks stuck in Queue. ", 1, "EQ", 1, flag);
		/**Restore Checker Server Back to Normal**/
		Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		variable.clear(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Browser.getBrowserInstance().delay(5);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J189.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
		/**Restore Checker Server Back to Normal**/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Browser.getBrowserInstance().delay(5);
	}
}