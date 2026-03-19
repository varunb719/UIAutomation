package com.interra.baton.testcaseSuite.Alerts;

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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F278 {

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
		attributeMap.put("SCENARIO", "<Verify that Proper Validation for Email Id are working.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F278");
		attributeMap.put("SVN_REVISION", "65230");
		attributeMap.put("Edition", "NotStandard");
		
	}

	public POS_GUI_F278 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F278.", 1);
		/** Add new user without email ID.  */
		TreeMap<String,String> User1 = new TreeMap<String, String>();
		User1.put("Name *", "user278");
		User1.put("Login ID *", "user278");
		User1.put("Password *", "user278");
		User1.put("Confirm Password *", "user278");
		User1.put("Email", "invalid");
		Accounts.accessAccounts().registerUser(User1, 1);
		WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
		String msg  = SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
		if(msg.equals("Email should be in a valid format"))
			this.objBrowser.objTLM.addReport("[ REPORT | Negative ] : Email should be in a valid format.", 1, "EQ",1, 1);
		else
			this.objBrowser.objTLM.addReport("[ REPORT | Negative ] : Email should be in a valid format. ", 1, "EQ",0, 1);
		WebElement webelement2 = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(webelement2, "closeButtonNode");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F278.", 1);
	}

}
