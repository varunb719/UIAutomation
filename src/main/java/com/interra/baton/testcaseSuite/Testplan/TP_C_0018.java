package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_C_0018 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "No changes can be made in Supported Format page for a test plan whose name contains '#' character");
		attributeMap.put("JIRA_ID", "BTN_34822");
		attributeMap.put("TESTCASE_ID", "TP_C_0018");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("FIX_VERSION", "7.5 WE 64-bit");

	}

	public TP_C_0018(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for BTN_34822 . ",1);
		/***Import the required test plan**/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()  +"batonDump" + File.separator+"TestPlan"+File.separator+"Customer_Issues"+File.separator+"#CINEMA.xml";
		try {
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
		} 
		catch (Exception e) {
		}
		/***Open the test plan***/
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("#Cinema");
		/**Open Supported Formats in Test Plan Settings.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().testplanSettingsSection("#Cinema","Supported Formats",1);
		/***Click on Checkbox after DNxHD Video**/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("DNxHD/DNxHR Video");
		if(chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(3);
			if(!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox ONCE AGAIN. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			}
		}
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/**Accept popup**/
//		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		if(popup != null) {
//			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
//				if(elem.getText().trim().contains("OK")) {
//					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//					break;
//				}
//			}
//		} else {
//			TLM.accessTLM().addReport("[EXCEPTION | executeTestcase] : Save Confirmation popup does not appear. ", 1);
//		}
		/***Verify Toaster message***/
		//Browser.getBrowserInstance().delay(2);
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Toaster message verified. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for BTN_34822. ", 1);
		/**Delete the above imported test plan***/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("#Cinema");
	}
}