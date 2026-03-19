package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU1 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verifyif wrong credentials are provided while registering LDAP server then Error message Should be Reported. "
				+ "Check for Wrong host name"
				+ "Check for Wrong Port"
				+ "Check for wrong Binding DN And password Check for Wrong Port");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU1, POS_GUI_LUGU2, POS_GUI_LUGU3");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU1.", 1);

		/**** Go to Setup-> Account--> LDAP server page ****/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		/**** Specify Host = localhost, Port = 389 And Bind DN as "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com" And password as “CMmzG^t6HUhw” ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "localhost");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		
		Accounts.accessAccounts().registerLDAPServer(data);
		
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error message “Could not connect to LDAP server”", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("Could not connect to LDAP Server"), 1);
		
		WebElement cancel = CommonUtility.getDisplayedElement("POPUP_CLOSE_BUTTON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : POPUP closed", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(cancel), 1);
		
				
		/**** Specify wrong port number as Specify Host = 192.168.4.123, Port = 38 And Bind DN as "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com" And password as “CMmzG^t6HUhw” ****/
		data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "38");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		
		Accounts.accessAccounts().registerLDAPServer(data);
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error message 'Could not connect to LDAP server'", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("Could not connect to LDAP Server"), 1);
		
		cancel = CommonUtility.getDisplayedElement("POPUP_CLOSE_BUTTON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : POPUP closed", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(cancel), 1);
		
		/**** Specify Host = 192.168.4.123, Port = 389 And Bind DN as "media" and password as “xp2kal1” ****/
		data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "media");
		data.put("Bind password", "xp2kal1");
		
		Accounts.accessAccounts().registerLDAPServer(data);
		
				
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tooltip message 'Invalid Bind Distinguish Name' ", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("LDAP credentials provided are invalid"), 1);
				

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU1", 1);
		
	}
}
