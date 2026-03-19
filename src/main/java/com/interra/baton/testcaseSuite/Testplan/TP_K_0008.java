
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_K_0008 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String,String> usermap;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that newly created admin user can add Eye Ball QC checks. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_K_0008");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0008(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0008", 1);
		/******** Go to testplan page. ***********/
		
		usermap= new TreeMap<String, String>();
		usermap.put("Name *", "Admin1141");
		usermap.put("Login ID *", "Admin1141");
		usermap.put("Password *", "Admin1141");
		usermap.put("Confirm Password *", "Admin1141");
		Accounts.accessAccounts().registerUser(usermap, 1);
		/** Edit roles of a user. **/
		HashMap <String, String> LoginID2 = new HashMap <String, String>();
		LoginID2.put("Login ID", "Admin1141");
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("System Administrator", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Role);
		data.put("Login ID", LoginID2);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "QCCheck1141");
		map.put("Label *", "EyeBallQC1141");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
		
		
			
		/********Verify New Eye Ball QC check added ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("EyeBallQC1141");
		HashMap<String, HashMap<String, String>> data1 = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data1.get("EyeBallQC1141").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0008", 1);
		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
	}
}
