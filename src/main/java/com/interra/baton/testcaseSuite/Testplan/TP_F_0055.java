package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_F_0055 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that Test plan level diff is displayed and getting highlighted in Testplan Tab while comparing the testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_F_0055");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_F_0055(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_F_0055", 1);
		/*** Creating Testplan2 after enabling TestPlan Level  0 (Only Eyeball) ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_F_0055_A");
		WorkflowstageValues.put("Test Plan Level:", "0 (Only Eyeball)");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Containers");
		ElementeryFormats.put("Containers", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
		
		/*** Creating Testplan2 after enabling TestPlan Level  3 (Full Decoding) ***/
		WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		WorkflowstageValues = new TreeMap<String, String>();
		DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_F_0055_B");
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		ElementeryFormats = new TreeMap<String, ArrayList<String>>();
	    Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Containers");
		ElementeryFormats.put("Containers", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
		int res1 = TestplanNew.accessTestplanNew().testPlanComparision("TP_F_0055_A","TP_F_0055_B","Test Plan","Level");
		TLM.accessTLM().addReport("Difference between Testplan1 and Testplan2 is found",1,"EQ",res1,0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_F_0055", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0055_A");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0055_B");
	}

}
