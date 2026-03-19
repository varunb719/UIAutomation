package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F474 {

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
		attributeMap.put("SCENARIO", "<Verify saving http alert for testplan alert when http listner is not accessible after validating it and then start listner and generate alert.>");
		attributeMap.put("JIRA_ID", "BTN-36141");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F474");
		attributeMap.put("SVN_REVISION", "95384");
	}

	public POS_GUI_F474 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F474.",1);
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
		/***Navigate to Alerts**/
		Navigator.navigateTo("Alerts");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/***Click on TestPlan Alert**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONFORMANCECHECK_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("tpAlerts")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on TestPlan alerts. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
//		Browser.getBrowserInstance().delay(3);
//		/***Click on Create**/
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
				textbox.sendKeys("F474_TPAlert");
				Browser.getBrowserInstance().delay(3);
			}
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Click to select Testplan")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking to select test plan. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
			WebElement testplanchkbox = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("MP4 Test Plan");
			if(testplanchkbox != null) {
				if(!testplanchkbox.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to select option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(testplanchkbox), 1);
					Browser.getBrowserInstance().delay(2);
					if(!testplanchkbox.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox ONCE AGAIN to select option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(testplanchkbox), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			outer :for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
					ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj())) {
				if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitDialogFocused")) {
					for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						if(null != ele.getAttribute("type") && ele.getAttribute("type").contains("button") && ele.getAttribute("value").contains("OK")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on OK Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
							Browser.getBrowserInstance().delay(5);
							break outer;
						}
					}
				}
			}
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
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
				Browser.getBrowserInstance().delay(2);
				String localIP =SuiteUtility.accessSuiteUtility().getSystemIP();
				Browser.getBrowserInstance().delay(3);
				httptextbox.sendKeys("http://"+localIP+":8088");
				Browser.getBrowserInstance().delay(3);
			}
			/***Now Click on Validate to get toaster message***/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null!= elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("data-dojo-attach-point").contains("validateHTTP")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Validate Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(1);
			int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("HTTP Address is not accessible");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster Message received. ", 1, "EQ", toaster, 1);
			/***Now click on Save Button on popup**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("create")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Create Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
		}else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not found. ", 1);
		}
		/**Verify that the Alert is created***/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null!= elem.getAttribute("title") && elem.getAttribute("title").contains("F474_TPAlert")) {
				flag=1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Alert is created. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F474.", 1);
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
		}
	}
	



