package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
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
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;
import org.openqa.selenium.WebDriver;
public class TP_C_0008 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private XmlRpcClient Baton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that Baton shows the check box of supported format in disabled if user logged in Baton with Viewer credentials...");
		attributeMap.put("JIRA_ID", "BTN-22090,	BTN-26763");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0008");
		attributeMap.put("SVN_REVISION","<63489>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_C_0008(Browser browser) {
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
		if(Testplan.accessTestplan().isTestplanExists("TP_C_0008")==false){
			Testplan.accessTestplan().copyTestplan("Global Test Plan","TP_C_0008","OK");		
			TLM.accessTLM().addReport(" [ REPORT | TP_C_0008 ] :  TP_C_0008 testplan  is exist .. ",1, "EQ",1, 1);		
		}
		TreeMap<String,String> map = new TreeMap<String, String>(); 
		map.put("Name *","Viewer1");
		map.put("Login ID *","Viewer1");
		map.put("Password *","Viewer1");
		map.put("Confirm Password *","Viewer1");
		Accounts.accessAccounts().registerUser(map,1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("Viewer1","Viewer1",1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		ElementParser Templateparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb7 = Templateparser1.getElementObj();
		
		for( WebElement elem : ElementParser.accessParser().getListOfElements("option", wb7)){
			if(elem.getText().equals("50")){
				elem.click();
				break;
				}
			}
		
		Testplan.accessTestplan().testplanSettingsSection("TP_C_0008","Supported Formats",1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		WebElement wb = elementparser.getElementObj();
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats").getElementObj())) {
		   if(spanObj.getText().trim().equals("Elementary Image Formats")||spanObj.getText().trim().equals("Elementary Text Formats")||spanObj.getText().trim().equals("Elementary Audio Formats")||
		    	    			spanObj.getText().trim().equals("Elementary Video Formats")){
		    	    				spanObj.click(); 
		    			}
		    		}
		elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		wb = elementparser.getElementObj();
		for(WebElement elem1 :ElementParser.accessParser().getListOfElements("input",wb)){
		    if(elem1.getAttribute("type")!=null && elem1.getAttribute("type").equals("checkbox")){
					   if(elem1.isEnabled()!=false){
						   TLM.accessTLM().addReport(" [ REPORT | TP_C_0008 ] :  checbox is enabled for"+elem1.getAttribute("name"),1, "EQ",0, 1);
						   return;
					   }
				   }
			   }
		TLM.accessTLM().addReport(" [ REPORT | TP_C_0008 ] :shows the check box of supported format in disabled if user logged in Baton with Viewer credentials",1, "EQ",1, 1);
		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb= elementparser.getElementObj();
		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("input", wb)){
			if(Elem.getAttribute("value")!=null &&Elem.getAttribute("value").equals("Save Supported Formats")){
				TLM.accessTLM().addReport(" [ REPORT | TP_C_0008 ] : Save Supported Formats button is existed with Viewer credentials",1, "EQ",0, 1);
				   return;  
					   }
				    }
	 TLM.accessTLM().addReport(" [ REPORT | TP_C_0008 ] : Save Supported Formats button is not  existed with Viewer credentials",1, "EQ",1, 1);	  
		   }
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0008 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		//Delete a user created
		String [] account2={"Viewer1"};
		Accounts.accessAccounts().deleteAccounts(account2,"Users", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("TP_C_0008");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}