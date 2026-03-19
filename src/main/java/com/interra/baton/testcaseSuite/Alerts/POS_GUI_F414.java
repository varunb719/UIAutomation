package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F414 {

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
		attributeMap.put("SCENARIO", "<Verify that unable to create Profile alert if profile event is not selected.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F414");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F414 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F414.",1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Create Alert.  */
		String page = "Profile Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert_POS_GUI_F414");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Detailed Profile Alert E-mail");
		/**  Create new alert. **/
		this.objBrowser.setAPIStepMark(1); 
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int flag = 0;
		label : for (WebElement elem:ElementParser.accessParser().getListOfElements(
				"span",ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj())){
			if(elem.getAttribute("class").contains("tooltipimg")){
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(1);
				for (WebElement el : ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("TOOLTIPPERRORSPAN").getElementObj())){
					if(el.getText().equals("Please select an alert condition")){
						flag+=1;
						break label;
						}
					}
				}
			}
		System.out.println(flag);
		if(flag > 0){
			TLM.accessTLM().addReport("[REPORT | Testcase] : unable to create Profile alert if e-mail template is not available.",1,"EQ",1, 1);
			} else { 
				TLM.accessTLM().addReport("[REPORT | Testcase] : unable to create Profile alert if e-mail template is not available.",1,"EQ",0, 1);
				}
		/** Close the popup. */
	    WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",webelementpop)){
	    	try{
	    		if(elem.getAttribute("data-dojo-attach-point").equals("closeButtonNode")){
	    			elem.click();
	    			break;
	    			}
	    	    }catch(Exception e){}
	    }
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F414.", 1);
		
		
	}

}
