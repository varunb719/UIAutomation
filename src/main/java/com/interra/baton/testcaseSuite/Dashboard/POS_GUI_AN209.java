package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AN209 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	/** Checker stopped testcases. **/
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify Database tab present in Baton Health page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN209, POS_GUI_AN212");
		attributeMap.put("SVN_REVISION", "63054");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN209(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN209, POS_GUI_AN212.", 1);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");

//		ElementParser parser = ElementParser.accessParser().processElementAsForm("DASHBOARD_DATABASE");
//		WebElement elem = parser.getElementObj();
//		int flag =0;
//		for(WebElement elements : ElementParser.accessParser().getListOfElements("ALL", elem)){
//			System.out.println(elements.getText());
//			if(elements.getText().contains("Database is up and running")){
//				flag++;
//				break;
//			}
//		}
				
		int flag = 0;
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Database");	
		for (String str : list1) {
			if (str.contains(
					"Database is up and running")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AN209 ] : The text found is correct under Databse section inside System Health Summary",
				1, "EQ", flag, 1);
		int flag2 = 0;
		ArrayList<String> list2 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Verification Manager");	
		for (String str : list2) {
			System.out.println(str);
			if (str.contains(
					"Verification Manager(s) are up and running")) {
				flag2 = 1;
				break;
			}
		}

//		 parser = ElementParser.accessParser().processElementAsForm("DASHBOARD_VERIFICATIONMANAGER");
//		 elem = parser.getElementObj();
//		 flag =0;
//		for(WebElement elements : ElementParser.accessParser().getListOfElements("ALL", elem)){
//			System.out.println(elements.getText());
//			if(elements.getText().contains("Verification Manager(s) are up and running")){
//				flag++;
//				break;
//			}
//		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AN212 ] : The text found is correct under Verification section inside System Health Summary",
				1, "EQ", flag2, 1);
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN209.", 1);
	}

}
