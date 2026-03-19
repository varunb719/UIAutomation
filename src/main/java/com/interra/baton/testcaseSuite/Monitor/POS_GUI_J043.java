package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J043 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that message will be shown in the 'Task in Queue' page if checker which is registered with Baton are in Secondary state.  Not Applicable for MediaGrid >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J043");
		attributeMap.put("SVN_REVISION","63128");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_J043 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J043.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		
MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
Browser.getBrowserInstance().delay(10);
for (WebElement elem : ElementParser.accessParser().getListOfElements("li",
		ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
	
	System.out.println(elem.getText());// OLD MESSAGE: All (1) registered checker(s) are backup checkers. Tasks in queue won't be processed.
	if(elem.getText().contains("All 1 registered checker(s) are backup checkers. Tasks in queue won't be processed.")){
		TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Baton shows the message 'Checker (<checker address>) has been configured as Secondary checker successfully at <date,time>�. ...........", 1, "EQ",2, 2);
		return;
	}
	}

TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Baton shows the message 'Checker (<checker address>) has been configured as Secondary checker successfully at <date,time>� ..........", 1, "EQ",1, 0);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J043.",1);
		HashMap<String, String> variable2 = new HashMap<String,String>(); 
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		variable2.put(Localchecker, "Primary");
		
		Checkers.accessCheckers().changesCheckerPriority(variable2);
	}
}
