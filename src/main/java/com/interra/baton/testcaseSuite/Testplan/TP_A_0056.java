package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.*;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import org.openqa.selenium.WebDriver;
public class TP_A_0056 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private XmlRpcClient Baton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the testplan actions are not displayed to users with user/viewer log-in.....");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0056");
		attributeMap.put("SVN_REVISION","<63489>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_A_0056(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		Baton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
//		Copy any built in testplan
		TreeMap<String,String> map = new TreeMap<String, String>();
		map.put("Name *","Viewer1");
		map.put("Login ID *","Viewer1");
		map.put("Password *","Viewer1");
		map.put("Confirm Password *","Viewer1");
		Accounts.accessAccounts().registerUser(map,1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		this.Actions("User");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("Viewer1","Viewer1",1);
		this.Actions("Viewer1");
		}
	/*******************
	 * Clean the State *
	 *******************/
	private void Actions(String username){
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb1= elementparser1.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb1)){
			if(Elem.getText().equals("Test Plan Settings")){
				TLM.accessTLM().addReport(" [ Report | TP_A_0056 ] : Clicking done on the "+ Elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_SETTING_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
			if(Elem.getText().equals("Actions")){
				TLM.accessTLM().addReport(" [ Report | TP_A_0056 ] :Actions are not displayed to users with "+ username,
									1,"EQ",0, 1);
				return;
				}
			}
		TLM.accessTLM().addReport(" [ Report | TP_A_0056 ] : Actions are not displayed to users with "+ username,1,"EQ",1,1);
	
	}
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0056 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		//Delete a user created
		String [] account2={"Viewer1"};
		Accounts.accessAccounts().deleteAccounts(account2,"Users", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
     }
}