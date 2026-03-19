package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F161 {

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
		attributeMap.put("SCENARIO", "<Check that the options are not displayed for non-admin user>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F161,POS_GUI_F162");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F161 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F161.", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		/** Create new user. */
		TreeMap<String,String> User1 = new TreeMap<String, String>();
		User1.put("Name *", "newuser160");
		User1.put("Login ID *", "newuser160");
		User1.put("Password *", "newuser160");
		User1.put("Confirm Password *", "newuser160");
		Accounts.accessAccounts().registerUser(User1, 1);
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "newuser160");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("Test Plans Manager", "yes");
		Roles.put("User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Roles);
		data.put("Login ID", LoginID);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		try{
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					Browser.getBrowserInstance().delay(2);
					if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
						element.sendKeys(Keys.chord(Keys.CONTROL, "-"));
	    			}else{
	    				element.sendKeys(Keys.CONTROL + "-");
	    				}
					break;
					}
				}
			}catch(Exception e){}
		List<String> users = new ArrayList<String>();
		users.add("admin");
		users.add("newuser160");
		users.add("planner");
		for(String user : users){
			/** Login with new user. */
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(user,user,1);
			/** Goto Alert page. */
			Alerts.accessAlerts().selectSpecifiedAlertPage("Task Alerts");
			/** Click on HOme drop down button */
			Browser.getBrowserInstance().delay(3);
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
				}
			}
			/** Click on create button. */
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().selectFormButton(null, "Create");
			/** Check Both option. */
			int flag = 0;
			ElementParser PopUpParser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement wb2 = PopUpParser.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span",wb2 )){
				if(elem.getText().trim().equals("All Users") || elem.getText().trim().equals("Current User") ){
					flag += 1;
				}
			}
			if(user.equals("admin")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Check that 2 new checks in alerts is are present for [" + user  +"] user.",1,"EQ",flag, 2);
			}else if(user.equals("newuser160")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Check that 2 new checks in alerts is are not present for [" + user  +"] user.",1,"EQ",flag, 0);
			}else if(user.equals("planner")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Check that 2 new checks in alerts is are not present for [" + user  +"] user.",1,"EQ",flag, 0);
			}
			
			/** Close Pop up.*/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span",wb2 )){
				try{
					if(elem.getAttribute("role").equals("button") && elem.getAttribute("title").equals("Cancel")){
						WebUtility.accessWebUtility().clickElement(elem);
						break;
						}
					}catch(Exception e){}
				}
			}
		
		Browser.getBrowserInstance().delay(2);
		try{
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					Browser.getBrowserInstance().delay(2);
					if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
						element.sendKeys(Keys.chord(Keys.CONTROL, "+"));
	    			}else{
	    				element.sendKeys(Keys.CONTROL + "+");
	    				}
					break;
					}
				}
			}catch(Exception e){}
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F161.", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		String [] account={"newuser160"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
	}

}
