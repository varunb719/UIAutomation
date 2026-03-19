package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_I_0034 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to import the zip of multiple testplan and zip folder name is in unicode ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0034");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_I_0034(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_I_0034",1);
		
		Testplan.accessTestplan().importTestplan("TestPlans_ZIP" +File.separator + "호뮻호뮻호뮻.zip");
		//SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		//List of test case imported to verify
		ArrayList<String> imptestplans = new ArrayList<String>();
		imptestplans.add("Uni_TP1");
		imptestplans.add("Uni_TP2");
		imptestplans.add("Uni_TP3");
		
		
		if(Testplan.accessTestplan().isTestplanExists(imptestplans))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The imported test plans verified on Baton.", 1, "EQ", 1, 1);
		}else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The imported test plans couldnt be verified on Baton.", 1, "EQ", 0, 1);
			
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_I_0034 ] : Clean state execution initiated for TP_I_0034. Removing imported test plans. ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Uni_TP1");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Uni_TP2");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Uni_TP3");
		
	  }
}