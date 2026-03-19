package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W252 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the language detected for the mentioned stream is Estonian on profiling the file.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W252");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W252(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W252", 1);
		/**
		 * Delete All Previous profiles.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();

		parameters1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator
				+ "Baton Regression" + File.separator + "Baton_Regression_AEArea" + File.separator + "BatonArea"
				+ File.separator + "Issue_Streams" + File.separator + "AE_Area" + File.separator + "BTN-17698"
				+ File.separator + "cbc_mr_d_season_04_s04e12_telus_dv_test.mpg");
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
		 *Open the Verification Report.
		 */
		for (WebElement elm : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("FileNameLink")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Filename to open VR.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
			}
		}
		/**
		 * Navigate to other window to view the VR Report.
		 */
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Clicking on Info.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
			if(elem.getText().equals("Info")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Info Tab. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Verify the required content.
		 */
		int result = 0;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("taskinfotable")) {
				for (WebElement el : ElementParser.accessParser().getListOfElements("td", elem)) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : values : " + el.getText(), 1);
					System.out.println("Element inside is : " + el.getText());
					if (el.getText().contains("PID Language") && el.getText().contains("458 Estonian")) {
						result =1;
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Language reported for track 458 is Estonian. ", 1, "EQ", result, 1);
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W252", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}