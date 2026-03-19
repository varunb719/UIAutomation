package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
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

public class POS_GUI_F168 {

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
		attributeMap.put("SCENARIO", "<check that for system alert there is no option to send the alert for other users.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F168");
		attributeMap.put("SVN_REVISION", "66225");
	}

	public POS_GUI_F168 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F168.", 1);
		/** Goto Alert page. */
		Alerts.accessAlerts().selectSpecifiedAlertPage("System Alerts");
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
		/** Check all User option. */
		int flag = 1;
		ElementParser PopUpParser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement wb2 = PopUpParser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb2 )){
			if(elem.getText().equals("All Users")){
				flag = 0;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : System Alert has no option to send the alert for other users.",1,"EQ",flag, 1);
		/** Close Pop up.*/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",wb2 )){
			try{
				if(elem.getAttribute("role").equals("button") && elem.getAttribute("title").equals("Cancel")){
					WebUtility.accessWebUtility().clickElement(elem);
					}
				}catch(Exception e){}
			}
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F168.", 1);
	}

}
