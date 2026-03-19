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

public class POS_GUI_F303 {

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
		attributeMap.put("SCENARIO", "<Check that only numbers are accepted in the field "
				+ "Interval between VM/Checker down and reporting time.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F303");
		attributeMap.put("SVN_REVISION", "65230");
	}

	public POS_GUI_F303 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F303.", 1);
	this.objBrowser.setAPIStepMark(1);
	ArrayList<String> list = new ArrayList<String>();
	list.add("Interval between VM/Checker down and reporting time");
	list.add("Edit");
	list.add("abc");
	TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
	TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
	innermap.put("Connection Preferences", list);  
	map.put("2",innermap);
	Others.accessOthers().editbatonSystemSettings(map);
	Browser.getBrowserInstance().delay(3);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	String s = SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
	System.out.println("Tool Tip :" + s);
	if(s.equals("The value entered is not valid.")){
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Baton shows error message  user enter other than number.", 1, "EQ",1, 1);
	} else{
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Baton shows error message  user enter other than number.", 1, "EQ",0, 1);
	}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F303.", 1);
		}

}
