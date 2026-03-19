package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F483 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify if naming convention of http address is invalid , then http alert should not get save in Baton.>");
		attributeMap.put("JIRA_ID", "BTN-36141");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F483");
		attributeMap.put("SVN_REVISION", "95667");
	}

	public POS_GUI_F483 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F483.",1);
		/** Delete Alerts. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		//SuiteUtility.accessSuiteUtility().killPythonProcess();
		/***Navigate to Alerts**/
		Navigator.navigateTo("Alerts");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/***Click on Task Alert**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONFORMANCECHECK_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("taskAlerts")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Task alerts. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(3);
		/***Click on Create**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().contains("Create")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Create Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Create");
		Browser.getBrowserInstance().delay(5);
		/**Now fetch the popup elements.**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup!= null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Exists for Creating Alerts.", 1);
			WebElement textbox= SuiteUtility.accessSuiteUtility().getInputElementAfterText("Name *");
			if(textbox != null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on textbox after name . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(textbox), 1);
				textbox.clear();
				Browser.getBrowserInstance().delay(2);
				textbox.sendKeys("F483_TaskAlert");
				Browser.getBrowserInstance().delay(3);
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
				if(elem.getAttribute("class").contains("dijitReset dijitStretch dijitButtonNode")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking to open dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
			WebElement taskchkbox = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("Task is Started *");
			if(taskchkbox != null) {
				if(!taskchkbox.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to select option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(taskchkbox), 1);
					Browser.getBrowserInstance().delay(2);
					if(!taskchkbox.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox ONCE AGAIN to select option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(taskchkbox), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			WebElement chkbox = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("Send an HTTP Message");
			if(chkbox!= null) {
				if(!chkbox.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable Alert. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
					Browser.getBrowserInstance().delay(2);
					if(!chkbox.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox ONCE AGAIN to enable Alert. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			WebElement httptextbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Send an HTTP Message");
			if(httptextbox!= null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Textbox to enter address. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(httptextbox), 1);
				Browser.getBrowserInstance().delay(2);
				httptextbox.clear();
				String localIP =SuiteUtility.accessSuiteUtility().getSystemIP();
				Browser.getBrowserInstance().delay(3);
				httptextbox.sendKeys("http://"+"8088:"+localIP);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on textbox after name . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(textbox), 1);
				Browser.getBrowserInstance().delay(2);
			}
			/***Now Click on Validate to get toaster message***/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null!= elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("data-dojo-attach-point").contains("validateHTTP")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Validate Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			//8x
		//	int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("Invalid HTTP URL (Example: http://www.domain.com)");
			int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("HTTP Address is not accessible");
			
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster Message received. ", 1, "EQ", toaster, 1);
			/***Now click on Save Button on popup**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("create")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Create Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			int tooltip = SuiteUtility.accessSuiteUtility().verifyToolTipText("Invalid HTTP Address");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Alert does not get saved and correct tooltip appears. ", 1, "EQ", (popup != null && tooltip ==1)?1:0, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not found. ", 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F483.", 1);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete Alerts. */
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF");
		} catch (Exception e) {

		}
		}
	}
