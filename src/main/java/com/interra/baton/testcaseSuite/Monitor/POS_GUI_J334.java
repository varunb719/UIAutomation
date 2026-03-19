package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J334 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", " Verify that System-Status-> �Connections� tab -> �wake-up task scheduler�  button working properly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J334");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J334(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J334.", 1);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
		
		MonitorTask.accessMonitorTask().restoreDefaults();
//		Browser.getBrowserInstance().delay(2);
//		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		/**
//		 * Click on Restore Defaults Button.
//		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
//			if (null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
//					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
//		Browser.getBrowserInstance().delay(2);
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/BitStreams";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// To check in the tasks in progress page.
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		WebUtility.accessWebUtility().refreshBrowser();
		
		String before = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getAttribute("class").trim().equals("content link") && elem.getAttribute("name").trim().equals("Total")) {
				before = elem.getText();
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text Before of Total: "+before, 1);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setRowsPerPage("200");
		Browser.getBrowserInstance().delay(5);
		WebElement chkboxElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("CLASSIC1.MP3");
		if(!chkboxElem.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is selected to delete the file. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkboxElem), 1);
			Browser.getBrowserInstance().delay(2);
		}
		chkboxElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("CLASSIC1.MP3");
		if(!chkboxElem.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is selected ONCE AGAIN to delete the file. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkboxElem), 1);
			Browser.getBrowserInstance().delay(2);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is ALREADY selected to delete the file. ", 1);
		}
		/**Click on Delete button**/
		
		
		for(WebElement ele : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("deletebtn") && ele.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Delete"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : DELETE Button is clicked .", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		WebElement deletePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(deletePopup != null) {
			for(WebElement el : ElementParser.accessParser().getListOfElements("input", deletePopup)) {
				if(null != el.getAttribute("data-dojo-attach-point") && el.getAttribute("data-dojo-attach-point").contains("okButton") && el.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("OK"))) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
					Browser.getBrowserInstance().delay(4);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup does not appear on Deletion.", 1);
		}
//		String files[] = new String[] { "CLASSIC1.MP3"}; 
//		MonitorTask.accessMonitorTask().deleteTask(files, 1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String after = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getAttribute("class").trim().equals("content link") && elem.getAttribute("name").trim().equals("Total")) {
				after = elem.getText();
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : After Text of TOTAL : "+after, 1);
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J334 ] : Total count successfully got updated upon deletion of a feed. ...........",
				1, "EQ", (Integer.parseInt(before) > Integer.parseInt(after)) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J334", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}