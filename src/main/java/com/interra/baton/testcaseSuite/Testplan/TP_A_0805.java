package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0805 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton does not accept duration more than 1 frame for Freeze Frame."
				+ "Verify that Baton accept duration more than 2 frame for Freeze Frame.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0805,TP_A_0806, TP_A_0807, TP_A_0808");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0805(Browser browser) {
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
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0805,TP_A_1332, TP_A_1333, TP_A_1334",
				1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0805");

		Testplan.accessTestplan().openTestplan("TP_A_0805");

		Testplan.accessTestplan().selectTestplanSection("Video Quality");

		// To check the logs and check.
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> View = new ArrayList<String>();
		// View.add("Check");
		//
		// map.put("Clean Aperture", View);
		// Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		//
		// Testplan.accessTestplan().selectTestplanSection("MP4");

		HashMap<String, HashMap<String, HashMap<String, String>>> data4 = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		HashMap<String, HashMap<String, String>> FreezeFrames = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> Option1 = new HashMap<String, String>();
		Option1.put("more than", "1");
		Option1.put("unit", "frame(s)");
		FreezeFrames.put("Freeze Frame persists", Option1);
		data4.put("Check", FreezeFrames);
		Testplan.accessTestplan().editRestrictionPane("Freeze Frames", data4);
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		int flag = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (elem.getText().equals(
					"Invalid criteria specified for Freeze Frames > Freeze Frame persists. Error: Minimum allowed duration value is more than 2 frames.")) {
				flag++;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ Testcase | TP_A_0805 ] : Baton does not accept duration more than 1 frame for Freeze Frame.", 1,
				"EQ", flag, 1);

		SuiteUtility.accessSuiteUtility().closeBatonPopup();

		/*******************
		 * TP_A_1333 * Verify that Baton accept duration "more than" 2 frame
		 * for "Freeze Frame".
		 *******************/

		Option1.put("more than", "2");
		FreezeFrames.put("Freeze Frame persists", Option1);
		data4.put("Check", FreezeFrames);
		Testplan.accessTestplan().editRestrictionPane("Freeze Frames", data4);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag = 0;
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		this.objBrowser.objTLM.addReport(
				" [ Testcase | TP_A_0805 ] : Baton does  accept duration more than 2 frame for Freeze Frame.", 1, "EQ",
				flag, 1);

		/*******************
		 * TP_A_1334 * Verify that "less than" options should be removed for
		 * "Freeze Frame".
		 *******************/

		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
			if (elem.getText().equals("more than")) {
				elem.click();
				break;
			}
		}
		flag = 0;
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement wb = elementparser1.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (elem.getAttribute("aria-label") != null && elem.getAttribute("aria-label").trim().equals("less than")) {
				this.objBrowser.objTLM.addReport(
						" [ Testcase | TP_A_1334 ] :The less than option has been removed for Freeze Frame", 1, "EQ",
						0, 1);
				return;
			}
			if (elem.getAttribute("aria-label") != null && (elem.getAttribute("aria-label").trim().equals("more than")
					|| elem.getAttribute("aria-label").trim().equals("between"))) {
				flag++;

			}
		}

		this.objBrowser.objTLM.addReport(
				" [ Testcase | TP_A_0805 ] :  The less than option has been removed for Freeze Frame.", 1, "EQ", flag,
				2);
		
		for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}

		/*******************
		 * TP_A_1332 * Verify that Baton does not accept duration "betwen" 2
		 * frame and 6 frame for "Freeze Frame".
		 *******************/
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		flag = 0;
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "DropDown",
				"between", "Forward", 1);
		Browser.getBrowserInstance().delay(2);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit", "6",
				"Forward", 2);
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		
		
		
		JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		
		/*Click on HOme drop down button*/	// not working on 7.4
//		Browser.getBrowserInstance().delay(3);
//		for (WebElement element:ElementParser.accessParser().getListOfElements(
//				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
//			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
//				je.executeScript("arguments[0].scrollIntoView();", element);
//				element.click();
//				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
//			}
//		}
		
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	 
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		flag = 0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (tab1.getText().equals(
					"Invalid criteria specified for Freeze Frames > Freeze Frame persists. Error: Minimum allowed duration value is 3 frames.")) {
				flag++;
				break;

			}
		}

		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases ] :  The error will be thrown when value of the Frame < 2 is entered in the   â€œFreeze Frame Persistsâ€� field of the Freeze Frame check.",
				1, "EQ", flag, 1);

		SuiteUtility.accessSuiteUtility().closeBatonPopup();

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for TP_A_0805, TP_A_1333", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0805");
	}
}
