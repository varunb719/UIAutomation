package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W197 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that clicking on Toggle Side Bars will remove and bring back left and right pane.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W197");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W197(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W197", 1);
		// To delete other running files.
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3"
				+ File.separator + "Main Hoon Don.mp3");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Vector parameters2 = new Vector();
		parameters2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3"
				+ File.separator + "Err_Omkara.mp3");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters2);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Master Checkbox on Tasks Page. ", 1, "EQ",
				WebUtility.accessWebUtility()
						.clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),
				1);
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		/***  Click On Compare Button   ***/
		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("a", wb)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text on Element is : " + e.getText().trim(), 1);
			if (e.getText().trim().equals("Compare Reports")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on " + e.getText() + " button for Compare Reports Files", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(2);

		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("toggleSideBarsBtn")) {
				TLM.accessTLM().addReport(" [ REPORT | TestCase ] : 'Clicked On Toggle Side Bars" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);

		String display = null;
//		for (WebElement elm : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			if (null != elm.getAttribute("src") && elm.getAttribute("src").contains("content_hierarchy")) {
//				display = ElementParser.accessParser().getParentElement(elm).getAttribute("style");
//			}
//		}
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null != elm.getText() && elm.getText().contains("Content Hierarchy")){
				display = ElementParser.accessParser().getParentElement(elm).getAttribute("style");
			}
		}

		TLM.accessTLM().addReport("[REPORT | executetestcase] : Valu of DISPLAY Variable is : " + display, 1);

		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
			ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("toggleSideBarsBtn")) {
				TLM.accessTLM().addReport(" [ REPORT | TestCase ] : 'Clicked On Toggle Side Bars" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(10);

		String display1 = null;
//		for (WebElement elm : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			if (null != elm.getAttribute("src") && elm.getAttribute("src").contains("content_hierarchy")) {
//				display1 = ElementParser.accessParser().getParentElement(elm).getAttribute("style");
//			}
//		}
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null != elm.getText() && elm.getText().contains("Content Hierarchy")){
				display1 = ElementParser.accessParser().getParentElement(elm).getAttribute("style");
			}
		}

		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value of Display1 Variable defined is : " + display1,
				1);

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Functionality of button 'Toggle button' present at bottom of comparison window of VR found to be correct",
				1, "EQ", (display.contains("block") && display1==null) ? 1 : 0, 1);
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W197", 1);
		/** Delete Profiled Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}