package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y407 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify search all option is added under “auto QC result” dropdown and search is proper as expected.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y407, POS_GUI_Y407 , POS_GUI_Y408 , POS_GUI_Y409 ,POS_GUI_Y410 ,POS_GUI_Y411");
		attributeMap.put("SVN_REVISION", "65370");
	}

	public POS_GUI_Y407(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y407 ..... ", 1);

		// To schedule a file.
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg2";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		// To create the search criteria.
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation());
		map1.put("Content Location", list);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map, map1, "OFF", "POS_GUI_Y391");
		
		//To logout and again login.
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);		

		// To check if the search is saved successfully.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");

		int flag = 0;
		ElementParser editElement = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement editWB = editElement.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", editWB)) {
			if (elem.getAttribute("class") != null
					&& elem.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents")) {
				WebUtility.accessWebUtility().clickElement(elem);
				flag = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : A drop down having all saved filter in option should be available on top right corner of page beside search even after logout and again login... .",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y392 ..... ", 1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y391");
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

	}
}