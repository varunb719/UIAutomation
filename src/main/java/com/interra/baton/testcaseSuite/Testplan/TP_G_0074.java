package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0074 {
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that Frame layout check should be disable under Video Track properties and BWF audio check should be disable under supported format if we create a  AS 10 Shim HIGH_HD_2014 (25fps)  Test Plan from Built in Test Plans.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0074");
		attributeMap.put("SVN_REVISION", "89379");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0074(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***  Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0074 ]",1);
		/***  Create TestPlan from Built in Test Plan  ***/
		int Confirmationflag = 1;
	    TreeMap<String,TreeMap<String,String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String,String>>();
	    TreeMap<String,String> WorkflowstageValues = new TreeMap<String,String>();
		WorkflowstageValues.put("Test Plan Level:","3 (Full Decoding)");
		TreeMap < String, String> DescriptionValues = new TreeMap<String,String>(); 
		DescriptionValues.put("Name:","TP_G_0074");
		DescriptionValues.put("Summary:","Summary");
		DescriptionValues.put("Description:","Description");
		WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		WorkflowstageAndDescription.put("Description",DescriptionValues);
		TreeMap<String,ArrayList<String>> ElementeryFormats = new TreeMap<String,ArrayList<String>>();
		Testplan.accessTestplan().create_BuiltinTestPlan("AS 10 Shim HIGH_HD_2014 (25fps)", WorkflowstageAndDescription, ElementeryFormats, Confirmationflag);
		Testplan.accessTestplan().openTestplan("TP_G_0074");
		WebElement elem = null;
		/***   Select test plan section   ***/
		Testplan.accessTestplan().selectTestplanSection("MXF");
		/***   Select attribute   ***/
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
	    elem = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("Frame Layout");
		TLM.accessTLM().addReport("[Validation 1] : Frame Layout Check is Disable ",1, "EQ", elem.isSelected()? 0 : 1, 1);
		/***  Click on log Tab on 3rd right pane  ***/
		Testplan.accessTestplan().ClickOnLogOrCheckTab("Log");
		elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Frame Layout");
		TLM.accessTLM().addReport("[Validation 1] :Frame Layout Log is Enable ", 1, "EQ", elem.isSelected()? 1 : 0, 1);
		Testplan.accessTestplan().testplanSettingsSection("TP_G_0074", "Supported Formats", 0);
		elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("BWF Audio");
		TLM.accessTLM().addReport("[Validation 2] : BWF Audio (Check) is disable ", 1, "EQ", elem.isSelected()? 1 : 0, 0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0074", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0074");
	}
}
