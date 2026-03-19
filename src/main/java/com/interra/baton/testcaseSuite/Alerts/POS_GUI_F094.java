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

public class POS_GUI_F094 {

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
		attributeMap.put("SCENARIO", "<Verify that user can enable and disable the alert created by same user.>");
		attributeMap.put("JIRA_ID", "BTN-28283");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F094");
		attributeMap.put("SVN_REVISION", "63609");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F094 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F094.", 1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Delete all alerts. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Login with planner. **/
		try{
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin("planner","planner",1);
			}
			catch(Exception e){
				System.out.println("Alreday baton is logout");
			}
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","EnableAlert");
		alertInfo.put("When","Result is Partial");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Disable the alert*/
		List<String> alertlist1 = new ArrayList<String>();
		alertlist1.add("EnableAlert");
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
		/** Delete all alerts. */
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Create Alert.  */
		String Testplanpage = "Test Plan Alerts";
		HashMap<String,String> alertInfo1 = new HashMap<String,String>();
		alertInfo1.put("Name","EnableTestPlanAlert");
		alertInfo1.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo1.put("When","Result is Partial");
		alertInfo1.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo1.put("Using Template","New Template");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(Testplanpage, alertInfo1);
		/** Disable the alert*/
		List<String> alertlist2 = new ArrayList<String>();
		alertlist2.add("EnableTestPlanAlert");
		Alerts.accessAlerts().enableDisableAlert(alertlist2,"Disable");
		/** Validation*/
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb2 = elementparser2.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb2)){
			if(elem.getAttribute("src").contains("false")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : TestPlan Alert get disable sucessfully.",1,"EQ",1, 1);
			} else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : TestPlan Alert get disable sucessfully.",1,"EQ",0, 1);
			}
		}
		/** Enable the alert*/
		Alerts.accessAlerts().enableDisableAlert(alertlist2,"Enable");
		/** Validation*/
		ElementParser elementparser22 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb22 = elementparser22.getElementObj();
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb22)){
			if(elem.getAttribute("src").contains("true")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : TestPlan Alert get Enable sucessfully.",1,"EQ",1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : TestPlan Alert get Enable sucessfully.",1,"EQ",0, 1);
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F094.", 1);
		/**  Delete Alerts.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		}

}
