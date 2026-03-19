package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W291 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that Content hierarchy is displayed in Profile report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W291");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W291(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W291", 1);
		/**
		 * Delete All Previous profiles.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams"
				+ File.separator + "CCD_final.mp4");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		/**
		 * Open the VR Report.
		 */
		Map<String, ArrayList<String>> data = new HashMap<String, ArrayList<String>>();
		data = VerificationReport.accessVerificationReport().openVRInNewWindow("CCD_final.mp4");
		/**
		 * Click on Collapse All icon.
		 */
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").equals("slideinHierarchy") && null!= elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("slideinHierarchy")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Collapse all icon on top left side. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Verifying if the hierarchy is collapsed.
		 */
		int flag = 1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.isDisplayed() && elem.getText().equals("Content")) {
				flag = 0;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Collapse of Left nav successful. ", 1, "EQ", flag, 1);
		/**
		 * Clicking on to expand the left nav.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("slideoutText") && elem.getText().equals("Content Hierarchy")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Content Hierarchy Button to exapnd hierarchy. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Verifying if the hierarchy expand or not.
		 */
		flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.isDisplayed() && elem.getText().equals("Content")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Collapse of Left nav successful. ", 1, "EQ", flag, 1);
		
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W291", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}