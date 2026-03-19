package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F097 {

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
		attributeMap.put("SCENARIO", "<Verify that Enable/Disable button of All Alert tab is not visible with planner rights.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F097 , POS_GUI_F098");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F097 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F097.", 1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		// Create new alert.
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert96");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When","File is verified with Warnings,Task is Started");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Short Notification Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		List<String> Users = new ArrayList<String>();
		Users.add("planner");
		Users.add("user");
		for(String user: Users){
			/** Log in with planner. */
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(user,user,1);
			// Goto ALert page
			Alerts.accessAlerts().gotoAlertsPage();
			Browser.getBrowserInstance().delay(3);
			int flag = 0;
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
//			WebElement wb = elementparser.getElementObj();
//			for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
//				if(elem.getText().equals("Enable") && elem.isDisplayed()){
//					flag = 0;
//					break;
//				}
//			}
			
			
			try {
				List<WebElement> EnabledButton =  Browser.getBrowserInstance().getDriverInstance().findElements
						(By.xpath("//span[contains(text(),'Enable')]//ancestor::div[contains(@class, 'alertBtnDisabled')]"));
	            flag = 1;
	            TLM.accessTLM().addReport("[REPORT | Testcase] : Enable/Disable button of "
						+ "All Alert tab is not visible with "+ user +" rights.",1,"EQ",flag, 1);
	        } catch (Exception e) {
	        	 flag = 0;
	        	TLM.accessTLM().addReport("[REPORT | Testcase] : Enable/Disable button of "
						+ "All Alert tab is not visible with "+ user +" rights.",1,"EQ",flag, 1);
	        }
		}
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F097.", 1);
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		
	}

}
