package com.interra.baton.testcaseSuite.Dashboard;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AN004 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on clicking “Baton Health” page user is able to navigate to Baton Health page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN004");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public POS_GUI_AN004 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN004",	1);

		
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		
		String[] healthpagetabs = {"System Health Summary","Content Location Connectivity","Checker Server","Test Plan",
				"Smart Folder","License","Verification Manager","Database","Resource Usage","Runtime Information"};
		
		for(String names : healthpagetabs){
	
			int flag = 0;
			WebElement form = ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a", form)) {
				if (elem.getText().contains(names)) {
					elem.click();
					flag = 1;
					break;
				}
			}
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AN004 ] : TAB IS PRESENT " +names ,1,"EQ", flag,1);
			
		}
		
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AN004",1); 
     }
	  
}

