package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_F_0056 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that Audio level diff is displayed and getting highlighted iin Testplan Tab while comparing the testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_F_0056, TP_F_0057");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_F_0056(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_F_0056", 1);
		/*** Creating Testplan2 after enabling TestPlan Level  0 (Only Eyeball) ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_F_0056_A");
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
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
		DescriptionValues.put("Name:", "TP_F_0056_B");
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		ElementeryFormats = new TreeMap<String, ArrayList<String>>();
	    Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Containers");
		ElementeryFormats.put("Containers", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
	
		Testplan.accessTestplan().openTestplan("TP_F_0056_A");
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("1 (Only Headers)");	
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(45);
		
		Testplan.accessTestplan().openTestplan("TP_F_0056_B");
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2 (Full Parsing)");	
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
	//	Browser.getBrowserInstance().delay(45);
		
		Navigator.navigateTo("TASKS");
		int res = TestplanNew.accessTestplanNew().testPlanComparision("TP_F_0056_A","TP_F_0056_B","Test Plan","Audio Level");
		TLM.accessTLM().addReport("Difference between Testplan1 and Testplan2 is found",1,"EQ",res,0);
		
		/***    TP_F_0057    ***/
	//	Browser.getBrowserInstance().delay(45);
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().openTestplan("TP_F_0056_B");
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(45);
		res = TestplanNew.accessTestplanNew().testPlanComparision("TP_F_0056_A","TP_F_0056_B","Test Plan","Audio Level");
		TLM.accessTLM().addReport("[ TP_F_0057 ] : Difference between Testplan1 and Testplan2 is found",1,"EQ",res,0);
  }

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_F_0056 and TP_F_0057", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0056_A");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0056_B");
	}

}
