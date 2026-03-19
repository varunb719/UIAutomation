package com.interra.baton.testcaseSuite.Unicode;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:For Mac
public class UNICODE_NEG_GUI_K006 {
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
		attributeMap
				.put("SCENARIO",
						"<Verify that application does not create a SMTP connection if value of Port is UNICODE Character>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_K006");
		attributeMap
				.put("SVN_REVISION",
						"71477");
	}

	public UNICODE_NEG_GUI_K006(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_K006 ..... ",
						1);
       
		/**
		 * Register a  SMTP  
		 */
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","baton@noida.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.2");
     	SMTP_ServerMAP.put("Port *","뮻호뮻호");
//     	SMTP_ServerMAP.put("Security *","starttls");
     	
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);     	
		if(s.equals("The value entered is not valid.")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not create a SMTP connection if value of Port is UNICODE.........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not create a SMTP connection if value of Port is UNICODE........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_K006 ..... ",
						1);
		
		 
		
	
	}
}
