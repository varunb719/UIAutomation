package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_G007 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that alert name can be maximum of 80 characters>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_G007");
		attributeMap
				.put("SVN_REVISION",
						"65081");
	}

	public NEG_GUI_G007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_G007 ..... ",
						1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Task_Abort_Interra_systems_Task_Abort_Interra_systems_Task_Abort_Interra_systems_Task_Abort_Interra_systems_Task_Abort_Interra_systems_Task_Abort_Interra_systems_Task_Abort_Interra_systems_");
		alertInfo.put("When","Task is Aborted");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		this.objBrowser.setAPIStepMark(1);
		Alerts.accessAlerts().addAlerts(page, alertInfo);
        WebElement wb= SuiteUtility.accessSuiteUtility().getBatonPopup();
        String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
        if(s.equals("Name cannot be more than 80 characters")){
        
        this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to create alerts with alert name more than of 80 characters..............."
						 + " .. ", 1, "EQ",1, 1);
        
		return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to create alerts with alert name more than of 80 characters.............."
						 + " .. ", 1, "EQ",0, 1);
        
		}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_G007 ..... ",
						1);
	
	}
}
