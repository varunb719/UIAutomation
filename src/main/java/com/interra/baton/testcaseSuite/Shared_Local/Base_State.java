package com.interra.baton.testcaseSuite.Shared_Local;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class Base_State {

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
		attributeMap.put("SCENARIO", "<Base State for SmartFolder_SHD Module..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "BaseState");
		attributeMap.put("SVN_REVISION", "64227");
	}

	public Base_State(Browser browser) {
		objBrowser = browser;

		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * @throws UnsupportedEncodingException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {

		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}

		
		if(true)
			return;
		// Creating Baton Object
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");


		JSONObject obj = new JSONObject();
		obj.put("locName", "SharedLocation");
		obj.put("login", "media");
		obj.put("password", "X5b4-NoFriPH");
		obj.put("location", new File(("\\\\192.168.4.181\\BatonGuiAutomation_SHARED")).toString());
		Vector SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
			} else {
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "SharedLocation");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(true)
			return;
		/** Get Baton Edition. */
		Object BatonEdition = null;
		try {
			BatonEdition = AdminBaton.execute("edition", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (!BatonEdition.toString().trim().equals("Enterprise Edition")) {
			System.out.println("No need to Register Checker as Baton is not Enterprise Edition");
		} else {
			try {
				AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
			} catch (Exception e) {
				System.out.println("No checker is registered");
			}
			/**
			 * Register Checker
			 */

			Vector Checker = new Vector();
			Checker.addElement(SuiteUtility.accessSuiteUtility().getSystemIP());
			Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
			try {
				AdminBaton.execute("Setup.Checkers.register", Checker);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		
		SharedStream = new Vector();
		SharedStream.addElement("xml");
		
		try{
				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension",SharedStream );
		}catch(Exception e){
			this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : Unable to delete XML extension>>> "+ e.getMessage(), 1,"EQ",0,1);
		}
		
		SharedStream.clear();
		SharedStream.addElement("jpg");
		try{
				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension",SharedStream );
		}catch(Exception e){
			this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : Unable to delete jpg extension>>> "+ e.getMessage(), 1,"EQ",0,1);
		}
		
		SuiteUtility.accessSuiteUtility().importTestPlan();
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		try {
			SuiteUtility.accessSuiteUtility().clickOKOnPopUP();
		} catch (Exception e) {
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ BASE STATE | cleanState ] : Base State Clean state. ", 1);
	}
}
