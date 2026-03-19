package com.interra.baton.testcaseSuite.Checker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E053 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user should be allowed to change the checker status from primary to secondary in enterprise edition.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E053,POS_GUI_E054,POS_GUI_E056,POS_GUI_E057");
		attributeMap.put("SVN_REVISION", "63915");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_E053(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E053.",1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/**  Get detail for default checker. */
		HashMap <String,String> data1 =null;
		data1 = Checkers.accessCheckers().getCheckerDetails(Localchecker);
		if(data1.get("Status").equals("Active"))
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker becomes Primary(Active) now..", 1, "EQ",1, 1);
		else
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker becomes Primary(Active) now..", 1, "EQ",0, 1);
		/**  Get details for secondary checker */		
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		HashMap <String,String> data =null;
		data= Checkers.accessCheckers().getCheckerDetails(Localchecker);
		if(data.get("Status").equals("Backup"))
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker becomes Secondary(Backup) now..", 1, "EQ",1, 1);
		else
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker becomes Secondary(Backup) now..", 1, "EQ",0, 1);
		/**  Get details of again converted to primary checker */
		HashMap<String, String> variable2 = new HashMap<String,String>(); 
		variable2.put(Localchecker, "Primary");
		
		Checkers.accessCheckers().changesCheckerPriority(variable2);

		HashMap <String,String> data2 =null;
		data2 = Checkers.accessCheckers().getCheckerDetails(Localchecker);
		if(data2.get("Status").equals("Active"))
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker becomes Primary(Active) now..", 1, "EQ",1, 1);
		else
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker becomes Primary(Active) now..", 1, "EQ",0, 1);
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E053.", 1);
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E053.",1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
	}

}



