package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F228 {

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
		attributeMap.put("SCENARIO", "<Verify that Viewer user is not able to add/modify/delete an email template.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F228");
		attributeMap.put("SVN_REVISION", "66094");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F228 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F228.", 1);
		List<String> User = new ArrayList<String>();
		User.add("planner");
		User.add("viewer");
		User.add("user");
		for(String user : User){
			/** log in with planner. */
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(user,user,1);
			/** Goto email template page. */
			Alerts.accessAlerts().gotoEmailAlertTemplatePage();
			/** Check Button. */
			ElementParser buttonElementParse =  ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement buttonWB = buttonElementParse.getElementObj();
			List<WebElement> button = ElementParser.accessParser().getListOfElements("input",buttonWB);
			if(button.size() == 0){
				TLM.accessTLM().addReport("[REPORT | Testcase] : " + user 
						+ " is not able to add/modify/delete an email template.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : " + user 
						+ " is not able to add/modify/delete an email template.",1,"EQ",0, 1);
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F228.", 1);
		try{
			Home.accessHome().batonLogout(1);
			}
			catch(Exception e){
				System.out.println("Alreday baton is logout");
			}
//			/** Again login Baton with new created user */
			Browser.getBrowserInstance().delay(3);
	   try{
			Home.accessHome().batonLogin("admin","admin", 1);
	   }
	   catch(Exception e){
		   System.out.println("Baton is login state");
	   }
		
	}

}
