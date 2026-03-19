package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0574 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the limit for failed task can not be more than the hard task limit.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0574");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0574 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0574 ...", 1);

		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		map.put("Start removing tasks when task count is more than (Hard cleanup limit)", "10");
		map.put("Number of tasks to retain (Soft cleanup limit)*", "9");
		map.put("Task Retention Policy", "ON");
		map.put("Number of failed tasks to retain", "ON");
		map.put("Number of failed tasks to retain", "11");
		Others.accessOthers().taskCleanUp(map);
		WebUtility.accessWebUtility().delayForPageLoad();
		
		String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);		
				
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Proper tooltip found when soft cleanup limit for failed task is greater than the soft cleanup limit. ... ",
				1, "EQ", (tooltip.contains("Valid Range : 1-9")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0574.", 1);
		
	}
}