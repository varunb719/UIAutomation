package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F264 {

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
		attributeMap.put("SCENARIO", "<Verify that Option to attach BVR report in Alert Email has been added in All Alert Templates.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F264");
		attributeMap.put("SVN_REVISION", "65010");
	}

	public POS_GUI_F264 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F264.", 1);
		/** import email alert template. */
		Alerts.accessAlerts().importEmailALertTemplate("Copy Detailed Alert E-mail 6_4", false);
		/** Go to Email Alert Template. */
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(3);
		/** Click on alert email template. */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem :List1){
			if(elem.getText().equals("Copy Detailed Alert E-mail 6_4")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		/** Click on Edit Button*/
		Browser.getBrowserInstance().delay(5);
		ElementParser buttonparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = buttonparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/** Check BVR Checkbox.  */
		ElementParser edittparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement editData = edittparser.getElementObj();
		List<WebElement> dataList = ElementParser.accessParser().getListOfElements("input", editData);
		for(WebElement value : dataList){
			if(value.getAttribute("name").equals("attachBvr")){
				if(value.isEnabled())
					TLM.accessTLM().addReport("[REPORT | Testcase] : Option to attach BVR report in Alert Email has been added in All Alert Templates",1,"EQ",1, 1);
				else
					TLM.accessTLM().addReport("[REPORT | Testcase] : Option to attach BVR report in Alert Email has been added in All Alert Templates",1,"EQ",0, 1);
				break;
				}
			}
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F264.", 1);
		List<String> array = new ArrayList<String>();
		array.add("Copy Detailed Alert E-mail 6_4");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
	}

}
