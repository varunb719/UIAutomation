package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J286 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the �Save Reports� button is appearing on the  Search page when the user selects more then one  finished or Completed file.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J286, POS_GUI_J289");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J286(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J286.", 1);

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
		
		//To wait for the task to get finished.
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Finished");
		map1.put("Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		
		WebElement wb = elementparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabel(wb, "aBcSDf.ts", "CheckBox", "ON", "Backward");
		
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "ABC", "CheckBox", "ON", "Backward");
		
		int flag = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", wb)){
			if(elm.getAttribute("class").contains("comboBtnEnabled") && elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))){
				flag = 1;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J286 ] : Save Reports button is appearing on the Recent Tasks page when the user selects more then one  finished or Completed file.T.........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J286", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}