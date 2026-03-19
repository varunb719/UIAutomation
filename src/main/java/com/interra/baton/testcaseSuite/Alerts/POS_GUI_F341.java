package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F341 {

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
		attributeMap.put("SCENARIO", "<Verify a that a New System Alert Baton machines are having "
				+ "different system time has been added as an option for  the field When in the "
				+ "section Send an Alert for Verification Tasks.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F341");
		attributeMap.put("SVN_REVISION", "65230");
//		attributeMap.put("Edition", "NotEnterprise");
//		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F341 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F341.", 1);
	HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
	/**  Create System Alert. **/
	String page = "System Alerts";
	HashMap<String,String> alertInfo = new HashMap<String,String>();
	alertInfo.put("Name","Alert341");
	alertInfo.put("When","A Checker Server is not responding");
	alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
	Alerts.accessAlerts().addAlerts(page, alertInfo);
	/** Delete Alert.  **/
	List<String> list1 = new ArrayList<String>();
	list1.add("Alert341");
	Alerts.accessAlerts().deleteAlert(list1, "OK");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F341.", 1);
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		}

}
