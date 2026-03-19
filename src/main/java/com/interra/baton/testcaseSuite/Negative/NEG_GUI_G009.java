package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_G009 {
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
						"<Verify that application does not create alert if HTTP field is blank.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_G009");
		attributeMap
				.put("SVN_REVISION",
						"71641");
	}

	public NEG_GUI_G009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_G009 ..... ",1);
		/**  Create Alert.  */
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		
		alertInfo.put("Name","New1");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When","Task is Started");
		alertInfo.put("Send an HTTP Message","ON");
		this.objBrowser.setAPIStepMark(1);
		
		Alerts.accessAlerts().addAlerts(page, alertInfo);
        WebElement wb= SuiteUtility.accessSuiteUtility().getBatonPopup();
        String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
		if(s.equals("This value is required.")){
        
        this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to create alerts when HTTP field is left blank..............."
						 + " .. ", 1, "EQ",1, 1);
        
		return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to create alerts when HTTP field is left blank.............."
						 + " .. ", 1, "EQ",0, 1);
        
		}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_G009..... ",
						1);
	
	}
}
