package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that auto refresh feature is working on the All task page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J017");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J017.", 1);

		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/296163103.gxf", "General eXchange Format (GXF) Test Plan", "null");
		
		// To go to the All tasks page.
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");

		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");

		int flag1 = 0;
		try {
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
				if(elm.getAttribute("class").contains("FileNameLink")  && elm.getText().contains("296163103.gxf")){
					flag1 = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			System.out.println("EXCEPTION FOUND");
		}
		
		System.out.println("FLAG1 is " + flag1);

		
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		int flag2 = 0;
		try {
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
				if(elm.getAttribute("class").contains("FileNameLink")  && elm.getText().contains("296163103.gxf")){
					flag2 = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			System.out.println("EXCEPTION FOUND");
		}

		
		System.out.println("FLAG2 is " + flag2);
		
		TLM.accessTLM().addReport("[ REPORT | POS_GUI_J017 ] : The auto refresh feature doesnot work when the auto refresh button was disabled ..... ",
				1, "EQ", (flag1 == 0 &&  flag2 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J017.", 1);
		
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}