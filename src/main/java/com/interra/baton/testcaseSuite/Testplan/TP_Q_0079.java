
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0079 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to copy check in testplan from VAST sections");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0079");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0079(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0079", 1);
		int flag =0;

		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("CreativeDurationMismatch");
		TestplanNew.accessTestplanNew().setCheckForFeature("CreativeCount");
		TestplanNew.accessTestplanNew().setCheckForFeature("CreativeType");
		TestplanNew.accessTestplanNew().setCheckForFeature("ImpressionCount");
		TestplanNew.accessTestplanNew().setCheckForFeature("MediaType");
			WebElement el = TestplanNew.accessTestplanNew().getRestrictionElementByName("value");
			WebUtilityNew.accessWebUtilityNew().setElementText(el, "Media");
		TestplanNew.accessTestplanNew().setCheckForFeature("TrackingElementCount");
		TestplanNew.accessTestplanNew().setCheckForFeature("VASTVersion");
		TestplanNew.accessTestplanNew().setCheckForFeature("VendorStatus");
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(10);
//		TestplanNew.accessTestplanNew().copyTestplan("TP_A_AllFormatTestPlan", "TP_Q_0079", "OK");
//		Testplan.accessTestplan().copyTestplan("TP_A_AllFormatTestPlan", "TP_Q_0079", "OK");
		Testplan.accessTestplan().copyTestPlanUsingAPI("TP_A_AllFormatTestPlan", "TP_Q_0079");
		TestplanNew.accessTestplanNew().openTestplan("TP_Q_0079");
		Testplan.accessTestplan().testplanSettingsSection("TP_Q_0079","Actions", 0);
		
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Disable check for all Auto QC features");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		
		Navigator.navigateTo("Test Plans");
		Testplan.accessTestplan().selectBasicAction("Copy Checks");
		Browser.getBrowserInstance().delay(5);
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		//Clicking on The Checkbox which will select all the Sub Folders and File in the Main Folder+
		WebUtility.accessWebUtility().editFormElementForLabel(el, "TP_A_AllFormatTestPlan", "RadioButton","ON","Backward");
//		el = el.findElement(By.xpath("*[text()='TP_Q_0079']/preceding::input[1]"));			
//				SuiteUtility.accessSuiteUtility().getInputElementBeforeText("TP_A_AllFormatTestPlan",1);
//		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().editFormElementForLabel(el, "TP_Q_0079", "CheckBox","ON","Backward");
		
//		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Select Checks to Copy");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		
		TestplanNew.accessTestplanNew().setLogForFeature("CreativeDurationMismatch");
		TestplanNew.accessTestplanNew().setLogForFeature("CreativeCount");
		TestplanNew.accessTestplanNew().setLogForFeature("CreativeType");
		TestplanNew.accessTestplanNew().setLogForFeature("ImpressionCount");
		TestplanNew.accessTestplanNew().setLogForFeature("MediaType");
		TestplanNew.accessTestplanNew().setLogForFeature("TrackingElementCount");
		TestplanNew.accessTestplanNew().setLogForFeature("VASTVersion");
		TestplanNew.accessTestplanNew().setLogForFeature("VendorStatus");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Copy Checks");
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Stay On This Page");
		Testplan.accessTestplan().openTestplan("TP_Q_0079");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		Browser.getBrowserInstance().delay(5);
		flag =0;
		flag+=TestplanNew.accessTestplanNew().getCheckState("CreativeDurationMismatch");
		flag+=TestplanNew.accessTestplanNew().getCheckState("CreativeCount");
		flag+=TestplanNew.accessTestplanNew().getCheckState("CreativeType");
		flag+=TestplanNew.accessTestplanNew().getCheckState("ImpressionCount");
		flag+=TestplanNew.accessTestplanNew().getCheckState("MediaType");
		flag+=TestplanNew.accessTestplanNew().getCheckState("TrackingElementCount");
		flag+=TestplanNew.accessTestplanNew().getCheckState("VASTVersion");
		flag+=TestplanNew.accessTestplanNew().getCheckState("VendorStatus");	
		
		TLM.accessTLM().addReport("TP_Q_0079 : VERIFICATION OF LOGS AND CHECKS BEING COPIED FROM SAMPLE SECTION.", 1, "EQ",flag,8);		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0079", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_Q_0079");
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
	
	}
}
