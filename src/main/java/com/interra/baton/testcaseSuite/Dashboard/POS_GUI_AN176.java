package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN176 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"Verify that Baton auto refreshes the 'System Alerts' on Baton Health page every min");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN176");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("SVN_REVISION","73889");
	}

	public POS_GUI_AN176(Browser browser) {
		objBrowser = browser;
		initializeTestcase();	
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN176 ..... ",1);
		Browser.getBrowserInstance().delay(5);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/***  Removing checker server   ***/
		try{
			AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No checker is registered");
		}
		
		/****     Verify the alert  ***/
		Browser.getBrowserInstance().delay(180);
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int flag = 0;
			
			ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");	
			for (String str : list1) {
				if (str.contains(
						"There are no checkers registered with Baton. Files won't be processed. Click here to rectify the problem.")) {
					flag = 1;
					break;
				}
			}
			
		this.objBrowser.objTLM.addReport("Baton auto refreshes the 'System Alerts' on Baton Health page every min",1,"EQ", flag, 1);
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		String previous1 = objBrowser.getDriverInstance().getWindowHandle();
		ArrayList<String> data = new ArrayList<String>();
		flag=0;
		Dashboard.accessDashBoards().goToBatonHealthPage("Checker Server");
		data = Dashboard.accessDashBoards().gettextfromBatonHealth();
		if(data.size()==0){
			flag=1;
		}
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Blank page is displayed in Baton Helat page as no Checker Server is registered  ... ",
				1, "EQ", flag, 1);
		if(!previous1.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous1);
		}
			Browser.getBrowserInstance().delay(20);
		
//			ElementParser parser = ElementParser.accessParser().processElementAsForm("BATONHEALTH_SYSTEMALERT");
//			WebElement elem = parser.getElementObj();
//			for(WebElement elements : ElementParser.accessParser().getListOfElements("div", elem)){
//				System.out.println(elements.getText());
//				if(elements.getText().contains("No checkers registered with Baton.") && elements.getAttribute("title")!=null && elements.getAttribute("title").contains("There are no checkers registered with Baton. Files won't be processed.")){
//					count++;
//					break outer;
//				}
//			}
//		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN176 ..... ",1);
		Checkers.accessCheckers().registerChecker_UsingAPI(SuiteUtility.accessSuiteUtility().localChecker(), "9000");
	}
}
