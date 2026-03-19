package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH049 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify file name is displayed if VR is open");
		attributeMap.put("JIRA_ID", "BTN-32925");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH049");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH049(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH049", 1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Click on Edit Button **/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(3);
		/**Click and set the valuie in the textbox**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equalsIgnoreCase("systemName") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("Clear the Text if any. ", 1);
				elem.clear();
				Browser.getBrowserInstance().delay(3);
				elem.sendKeys("test");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the Text to the Textbox. ", 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Save Button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);
		/**Check for updated title**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		String title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Updated title is visible on the Title bar of the page. ", 1, "EQ", (title.contains("test"))?1:0, 1);
		/**Navigate to the Tasks Page.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		/**Schedule any file**/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MXFStreams" +File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**Wait for Task to get finished**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open Verification Report**/
		Map<String, ArrayList<String>> data = new HashMap<String, ArrayList<String>>();
		data = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(!str.equals(parent)) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		Browser.getBrowserInstance().delay(4);
		title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Scheduled File name is visible on the Title bar of the page. ", 1, "EQ", (title.contains("10 minutes.mxf"))?1:0, 1);
		/**Close VR window**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
		/**Again click on Edit button***/
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(3);
		/***Set the blank value in the textbox and save**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equalsIgnoreCase("systemName") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("Clear the Text if any. ", 1);
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on Save Button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);
		/**Check for updated title**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Updated title is visible on the Title bar of the page. ", 1, "EQ", (title.contains("test"))?0:1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH049", 1);
		/**Delete All Tasks**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}