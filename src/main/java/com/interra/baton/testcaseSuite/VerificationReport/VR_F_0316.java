package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0316 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0316 : Verify that with 'ENTER' key press on single selected error, error detail dialog will be opened up.>");
		attributeMap.put("JIRA_ID", "BTN-30600");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0316");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0316(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0316", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		/**
		 * Delete all tasks present initially.
		 */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Schedule a File.
		 */
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to be finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		/**
		 * Start Review for task.
		 */
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		/**
		 * Select Detailed Report Template.
		 */
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**
		 * Click on Error Tab.
		 */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/**
		 * Expand all the errors.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("expandAll")
					&& elem.getAttribute("title").equals("Expand All")) {
				TLM.accessTLM().addReport(
						"[REPORT | executeTestcase] : Clicked on Expand All option in the top right corner. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select Error with Information.
		 */
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE").getElementObj())) {
			System.out.println(elem.getText());
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("synopsis")
					&& elem.getText().contains("The number of audio tracks in the System Stream does not match the specified criteria.")) {
				TLM.accessTLM().addReport("[REPORT | exeuteTestcase] : Clicked on error. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				if(popup != null) {
					TLM.accessTLM().addReport("[REPORT| executeTestcase] : Popup closed.  ", 1, "EQ", SuiteUtility.accessSuiteUtility().closeBatonPopupNew(), 1);
					Browser.getBrowserInstance().delay(2);
				}
				/**
				 * Now the element is in selected state and press enter.
				 */
				elem.sendKeys(Keys.ENTER);
				Browser.getBrowserInstance().delay(2);
				popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup appears on pressing Enter. ", 1, "EQ", (popup != null)? 1:0, 1);
				Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.sendKeys(Keys.ESCAPE).build().perform();
				elem.sendKeys(Keys.ESCAPE);
				Browser.getBrowserInstance().delay(5);
				popup = null;
				for(WebElement el : CommonUtility.getListOfElements("BATON_POPUP"))
				{	
					if(el.isDisplayed())
					{	popup = el;
						break;
					}
				}
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup disappears on pressing Escape. ", 1, "EQ", (popup == null)? 1:0, 1);
				break outer;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Close VR.
		 */
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0316.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
