package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J019 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that auto refresh feature is not working on tasks in Progress  page  if auto refresh feature is disabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J019");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("EDITION", "NotStandard,NotSL8");
	}

	public POS_GUI_J019(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J019", 1);
		/**Update checker details**/
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "8");
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Browser.getBrowserInstance().delay(5);
		Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/3737711.gxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/3737711.gxf", "General eXchange Format (GXF) Test Plan", "null");
		
		// To go to the All tasks page.
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");

		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");

		int flag1 = 0;
		try {
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
				if(elm.getAttribute("class").contains("FileNameLink")  && elm.getText().contains("3737711.gxf")){
					flag1 = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			System.out.println("EXCEPTION FOUND");
		}
		
		TLM.accessTLM().addReport("FLAG1 is " + flag1, 1);
		Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Browser.getBrowserInstance().delay(5);
		Browser.getBrowserInstance().delay(50);
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		int flag2 = 0;
		try {
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
				if(elm.getAttribute("class").contains("FileNameLink")  && elm.getText().contains("3737711.gxf")){
					flag2 = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			System.out.println("EXCEPTION FOUND");
		}

		System.out.println("FLAG2 is " + flag2);
		
		TLM.accessTLM().addReport("[ REPORT | POS_GUI_J019 ] : The auto refresh feature doesnot work when the auto refresh button was disabled  for task in queue page..... ",
				1, "EQ", (flag1 == 0 &&  flag2 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J019.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "8");
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Browser.getBrowserInstance().delay(5);
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}