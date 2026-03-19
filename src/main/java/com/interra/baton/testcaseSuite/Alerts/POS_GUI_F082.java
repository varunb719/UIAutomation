package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F082 {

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
		attributeMap.put("SCENARIO", "<Verify that there should not be any formatting error while creating "
				+ "test plan alert if the number of test plans is large say 92>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F082");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F082 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F082.", 1);
		/** Get mail details. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Create 92 Testplan .  */
		for(int i = 0 ; i < 75 ; i++){
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("CopiedTestPlan25");
			try{
				AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				}catch(Exception e){
					e.printStackTrace();
					}
		}
		/**  Create Alert.  */
		String page = "Test Plan Alerts";
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert082");
		alertInfo.put("Test Plan","CopiedTestPlan25");
		alertInfo.put("When","File is verified without Problems");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Using Template","New Template");
		/** Create new alert. **/
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		
		String Alert = "Alert082";
		HashMap<String,String> alertInfo1 = new HashMap<String,String>();
		alertInfo1.put("Send a TCP Message","OFF," + Localchecker + ",1729");
		alertInfo1.put("Send a UDP Message","OFF," + Localchecker + ",1234");
		// Create new alert.
		Alerts.accessAlerts().editAlert(Alert, alertInfo1);
		
		/** Delete Alert. **/
		ArrayList<String> list1 = new ArrayList<String>();
		list1.add("Alert082");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F082.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			TLM.accessTLM().addReport("[REPORT | cleanState] : Removed all Alerts. ", 1);
			}catch(Exception e){
				TLM.accessTLM().addReport("[MESS | cleanState] : Exception in removing all Alerts. ", 1);
				e.printStackTrace();
				}
		try{
			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector());
			TLM.accessTLM().addReport("[REPORT | cleanState] : Removed all Test Plans. ", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[MESS | cleanState] : exception in removing Test Plans. ", 1);
			System.out.println("No TestPlan to delete");
		}
		Browser.getBrowserInstance().delay(180);
		/** Import Testplan.  */
		try{
			SuiteUtility.accessSuiteUtility().importTestPlan();
		}catch(Exception e){}
		
		
		
	}

}
