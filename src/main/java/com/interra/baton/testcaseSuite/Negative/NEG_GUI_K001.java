package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
//TODO:For Mac
public class NEG_GUI_K001 {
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
						"<Verify that application does not create a SMTP connection if �Baton Email ID� field is blank>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_K001");
		attributeMap
				.put("SVN_REVISION",
						"65003");
	}

	public NEG_GUI_K001(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_K001 ..... ",
						1);
       
		/**
		 * Register a  SMTP  
		 */
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
     	SMTP_ServerMAP.put("Port *","25");
//     	SMTP_ServerMAP.put("Security *","starttls");
     	
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
		if(s.equals("This value is required.")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not create a SMTP connection if �Baton Email ID� field is blank..........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not create a SMTP connection if �Baton Email ID� field is blank.........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_K001 ..... ",
						1);
		
		 
		
	
	}
}
