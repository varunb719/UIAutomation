package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class NEG_GUI_D025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Baton would throw proper message if user give the name of test plan more than 80 char while creating test plan from content.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D025");
		attributeMap.put("SVN_REVISION", "<71973>");
		
	}

	public NEG_GUI_D025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D025..... ", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "/LXFStreams/Avcom/LEITCH6M", new String[] { "ALL" });
		HashMap<String, String> TestData = new HashMap<String, String>();
		TestData.put("Source", "Profile");
		TestData.put("Profile", "LEITCH6M");
		TestData.put("TestplanLevel", "3 (Full Decoding)");
		TestData.put("WorkFlowStage", "Analog Tape Ingest");
		TestData.put("Name", "abcdefghijabcdefghijabcdefghijabcdefghijabcdefghijabcdefghijabcdefghijabcdefghija");
		TestData.put("Confirmation", "Stay On This Page");

		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(30);
		/******** Click on create button. ***********/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
			if (Elem.getText().equals("Create")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + Elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);

		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("profileButton")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}

			Browser.getBrowserInstance().delay(2);

			/******** Select required Profiles. ***********/

			ElementParser Templateparser = ElementParser.accessParser()
					.processElementAsForm("TESTPLAN_PROFILE_LISTING");
			WebElement Templatewb = Templateparser.getElementObj();

			for (String profile : TestData.get("Profile").split(",")) {
				WebUtility.accessWebUtility().editFormElementForLabel(Templatewb, profile, "CheckBox", "ON", "Forward");
			}
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement innerelem : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
				if (null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(innerelem), 1);
					break;
				}
			}

			/******** Work on Work flow stage and level. ***********/
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement innerelem : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
				if (null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(innerelem), 1);
					break;
				}
			}
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement innerelem : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
				if (null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(innerelem), 1);
					break;
				}
			}
			/******** Enter Name Summary and description. ***********/
			WebElement Describepop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			if (TestData.containsKey("Name")) {
				for (WebElement innerelem : ElementParser.accessParser().getListOfElements("input", Describepop)) {
					if (innerelem.getAttribute("data-dojo-attach-point") != null
							&& innerelem.getAttribute("data-dojo-attach-point").contains("tpName")) {
						WebUtility.accessWebUtility().setElementText(innerelem, TestData.get("Name"));
						break;
					}
				}
			}

			/******** Click on Finish Button. ***********/
			WebElement finishpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement innerelem : ElementParser.accessParser().getListOfElements("input", finishpop)) {
				if (null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Finish")) {
					WebUtility.accessWebUtility().clickElement(innerelem);
					break;
				}
			}
			/******** Verify toaster Message ***********/

			String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
			if (s.equals("Test Plan name is too long.")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Negative ] : Baton application gives Toaster Message when Name of testplan is more than 80 characters"
								+ " .. ",
						1, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Negative ] :Baton application gives Toaster Message when Name of testplan is more than 80 characters"
								+ " .. ",
						1, "EQ", 0, 1);
			}
		}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D025 ..... ", 1);
		/******************** Delete Profile file.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}