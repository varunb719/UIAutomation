package com.interra.baton.testcaseSuite.Unicode;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class UNICODE_NEG_GUI_K004 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
						"<Verify that application does not create a SMTP connection if value of SMTP server has Unicode char.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_K004");
		attributeMap.put("SVN_REVISION",
						"71477");
	}

	public UNICODE_NEG_GUI_K004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_K004 ..... ",
						1);
       
		/**
		 * Register a  SMTP  
		 */
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","baton@noida.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","뮻호뮻호");
     	SMTP_ServerMAP.put("Port *","25");
//     	SMTP_ServerMAP.put("Security *","starttls");
     	
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     	String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(s.equals("Please enter a valid IP or Hostname.")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not create a SMTP connection if value of SMTP server has UNICODE char.........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not create a SMTP connection if value of SMTP server has UNICODE char........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_K004 ..... ",
						1);
		
		 
		
	
	}
}
