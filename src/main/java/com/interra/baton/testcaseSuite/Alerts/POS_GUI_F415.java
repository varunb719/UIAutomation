package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F415 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user is able to Enable/disable profile alert.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F415,POS_GUI_F416,POS_GUI_F417");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F415 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F415.", 1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Delete all alerts. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","EnableprofileAlert");
		alertInfo.put("When","Result is Partial");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Disable the alert*/
		List<String> alertlist1 = new ArrayList<String>();
		alertlist1.add("EnableprofileAlert");
		Alerts.accessAlerts().enableDisableAlert(alertlist1,"Disable");
		/** Validation*/
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb)){
			if(elem.getAttribute("src").contains("false")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get disable sucessfully.",1,"EQ",1, 1);
			} else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get disable sucessfully.",1,"EQ",0, 1);
			}
		}
		/** Enable the alert*/
		Alerts.accessAlerts().enableDisableAlert(alertlist1,"Enable");
		/** Validation*/
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb1 = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb1)){
			if(elem.getAttribute("src").contains("true")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get Enable sucessfully.",1,"EQ",1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get Enable sucessfully.",1,"EQ",0, 1);
			}
		}
		Alerts.accessAlerts().copyAlert("Task Alerts", "EnableprofileAlert" , "EnableprofileAlertCopy" , "OK");
		/** Delete a alert. **/
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		List<String> list1 = new ArrayList<String>();
		list1.add("EnableprofileAlert");
		list1.add("EnableprofileAlertCopy");
		Alerts.accessAlerts().deleteAlert(list1, "OK");
		/** Validate alert is exist. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Alert delete on button work Successfully .. ",1,"EQ",
				Alerts.accessAlerts().isAlertExists("EnableprofileAlert") ? 0 : 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F415.", 1);
		/**  Delete Alerts.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		}

}
