package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F263 {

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
		attributeMap.put("SCENARIO", "<Verify that Option Attach BVR report Should be present if new Email Template is created>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F263");
		attributeMap.put("SVN_REVISION", "65010");
	}

	public POS_GUI_F263 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F263.", 1);
		Alerts.accessAlerts().addEmailAlertTemplate("Template261");
		List<String> alertList = new ArrayList<String>();
		alertList.add("Detailed Alert E-mail");
		alertList.add("Task Summary Alert E-mail");
		alertList.add("Short Notification Alert E-mail");
		alertList.add("Template261");

		for(String alert : alertList){
			/** Go to Email Alert Template. */
			Alerts.accessAlerts().gotoEmailAlertTemplatePage();
			Browser.getBrowserInstance().delay(3);
			/** Click on alert email template. */
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
			for (WebElement elem :List1){
				System.out.println(elem.getText());
				if(elem.getText().equals(alert)){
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
					if(alert.equals("Template261")){
						System.out.println(value.isEnabled());
						if(value.isEnabled())
							System.out.println("Fail");					
						else
							System.out.println("Pass");
						break;
					}else{
						System.out.println(value.isEnabled());
						if(value.isEnabled())
							System.out.println("Pass");
						else
							System.out.println("Fail");
						break;
						}
					}
				}
			}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F263.", 1);
		List<String> array = new ArrayList<String>();
		array.add("Template261");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
	}

}
