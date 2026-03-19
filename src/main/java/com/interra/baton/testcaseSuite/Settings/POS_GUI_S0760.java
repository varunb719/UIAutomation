package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0760 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to register SMTP setting by using email ID as 'example@tvt.media'.");
		attributeMap.put("JIRA_ID", "BTN-35032");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0760");
		attributeMap.put("SVN_REVISION", "92401");
	}

	public POS_GUI_S0760(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0760", 1);

		/*******************
		 * POS_GUI_S0760*
		 *******************/
		/** Set SMTP Server Settings as required in the testcase **/
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","example@tvt.media");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
     	SMTP_ServerMAP.put("Port *","25");
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     	
     	TLM.accessTLM().addReport("[REPORT | executeTestcase] :  User is able to register SMTP setting by using email ID as 'example@tvt.media'. ", 1, "EQ", 1, 1);
     	
     	/**Revert above changes.**/
     	SMTP_ServerMAP.clear();
     	SMTP_ServerMAP.put("Baton Email Id *","btnreg11@nda.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
     	SMTP_ServerMAP.put("Port *","25");
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0760.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/**Revert the changes in case exception occurs in the executeTestcase() method.**/
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
		SMTP_ServerMAP.put("Baton Email Id *","btnreg11@nda.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
     	SMTP_ServerMAP.put("Port *","25");
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     	Browser.getBrowserInstance().delay(4);
	}
}
