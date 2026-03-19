package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_F067 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Baton shows the alert event Result is incomplete, Unknown or Partial>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F067");
		attributeMap.put("SVN_REVISION", "63536");
	}

	public POS_GUI_F067 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F067.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert67");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When","Result is Incomplete,Result is Unknown,Result is Partial");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Short Notification Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		Browser.getBrowserInstance().delay(5);
		Alerts.accessAlerts().gotoAlertsPage();
		/*Click on HOme drop down button*/
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		///////////////////////////////////////
		int Name = -1;
		int Event = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			Name = objTable.getColIdxOfHeader("Name");
			Event = objTable.getColIdxOfHeader("Events");
			if (Name > 0 && Event >0)
				break;
		}
		int flag = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",wb)) {
			Table objTable = new Table(elem);
			try{
				if(objTable.getCellInstance(0, Name).getText().contains("Alert67")) {
					if(objTable.getCellInstance(0, Event).getText().contains("Result is Incomplete")){
						if(objTable.getCellInstance(0, Event).getText().contains("Result is Unknown")){
							if(objTable.getCellInstance(0, Event).getText().contains("Result is Partial")){
								flag = 1;
								break;
								}
							}
						}
					}
				}catch(Exception e){}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton shows the alert event "
				+ "Result is incomplete, Unknown or Partial.",1,"EQ",flag, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F067.", 1);
		/**  Delete Alerts.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}

}
