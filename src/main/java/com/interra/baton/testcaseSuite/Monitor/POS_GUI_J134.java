package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J134 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "POS_GUI_J134 : Try to use the “down” button to check if the column name in “current column goes down." + 
						"POS_GUI_J135: Verify that to use the “down” button on last column name to check if the column name in “current column goes down. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J134 , POS_GUI_J135");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J134(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J134", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Click on Configure Columns Icon initially to restore defaults columns.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
//					&& null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
//				TLM.accessTLM().addReport(
//						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
//		Browser.getBrowserInstance().delay(2);
//		WebElement initialPopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
//		/**
//		 * Click on Restore Defaults button.
//		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", initialPopup)) {
//			if (null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
//					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
//						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
		/**
		 * Schedule two tasks.
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "example.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
//			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String secondPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("Normal");
		verifyFileParams2.addElement(secondPath);
		/*******************************************************************/
		try {
//			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for the tasks to complete.
		 */
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		/**
		 * Verify the position of File on Tasks Page.
		 */
		int FileCol = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("File");
			if (FileCol > 0) {
				System.out.println("Column initially is :" + FileCol);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Configure Columns Icon.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
//					&& null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
//				TLM.accessTLM().addReport(
//						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		
		ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wbc = ConfigureColumnButton.getElementObj();
		for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
			if(e.getAttribute("title").contains("Configure Columns")){
				TLM.accessTLM().addReport(" Clicked on configure button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
				
		}

		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**
		 * Check the position of File on the Popup.
		 */
		List<String> popupelemlist = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if(elem.getText() != null && !elem.getText().isEmpty()){
				popupelemlist.add(elem.getText());
			}
		}
		/**
		 * Click on Down Arrow against File.
		 */
		boolean result = false;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("grtext")
					&& elem.getText().equals("File")) {
				// popup.findElements(By.cssSelector("li[value='Result']")).size();
				result = true;
			}
			/****************************/
			if (result) {
				for (WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(elem)) {
					if (ele.getAttribute("class").equals("movementmakers")) {
						for (WebElement imgelem : ElementParser.accessParser().getListOfElements("img", ele)) {
//							if (null != imgelem.getAttribute("src")
//									&& imgelem.getAttribute("src").contains("move-bottom")) {
							if (null != imgelem.getAttribute("class")
									&& imgelem.getAttribute("class").contains("actionsables task_icon_move_bottom")) {
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on Down Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on Down Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								break outer;
							}
						}
					}
				}
			}
			/****************************/
		}
		/**
		 * for Baton Version , last configured column is More Options by DEFAULT
		 */
		boolean file = false;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("grtext")
					&& elem.getText().equals("More Options")) {
				file = true;
			}
			/****************************/
			if (file) {
				for (WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(elem)) {
					if (ele.getAttribute("class").equals("movementmakers")) {
						for (WebElement imgelem : ElementParser.accessParser().getListOfElements("img", ele)) {
							if (null != imgelem.getAttribute("class")
									&& imgelem.getAttribute("class").contains("actionsables task_icon_move_bottom")) {
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on Down Arrow Against Result . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								break outer;
							}
						}
					}
				}
			}
			/****************************/
		}
		/**
		 * Click on Apply Button on popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("apply") && null != elem.getAttribute("value")
					&& elem.getAttribute("value").equals("Apply")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Apply Button on Popup. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Close the Popup.
		 */
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Close the Baton Popup. ", 1, "EQ",
				SuiteUtility.accessSuiteUtility().closeBatonPopupNew(), 0);
		/**
		 * Verify the position of result on the task home page.
		 */
		Navigator.navigateTo("TASKS");
		int newFileCol = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			newFileCol = objTable.getColIdxOfHeader("File");
			System.out.println("New value of File column is : " + newFileCol);
			if (newFileCol > 0) {
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Order displayed is changed by user.", 1, "EQ",
				(FileCol == newFileCol) ? 0 : 1, 1);
		/**
		 * Restore Columns back to default.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
//					&& null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
//				TLM.accessTLM().addReport(
//						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		ElementParser ConfigureColumnButton1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wbc1 = ConfigureColumnButton1.getElementObj();
		for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc1)){
			if(e.getAttribute("title").contains("Configure Columns")){
				TLM.accessTLM().addReport(" Clicked on configure button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
				
		}
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup1 != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**
		 * Verify that the result is at the same position
		 */
		List<String> popupelemListverify = new ArrayList<String>();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("p", popup1)) {
			if(elem.getText() != null && !elem.getText().isEmpty()) {
				popupelemListverify.add(elem.getText());
			}
		}
		/**
		 * For Baton version 7.5, check index of Action Details.
		 */
		int initialresultindex = popupelemlist.indexOf("More Options");
		int latestresultindex = popupelemListverify.indexOf("More Options");
		System.out.println("Initial More Options index: "+ initialresultindex);
		System.out.println("After More Options index" + latestresultindex);
		int flag1=0;
		if (latestresultindex == initialresultindex) {
			flag1=1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : More Options index is not updated when Configure Columns is clicked again as it is the last column.", 1, "EQ", flag1, 1);
		/**
		 * Verify File index in current column list on popup.
		 */
		int initialfileindex = popupelemlist.indexOf("File");
		int latestfileindex = popupelemListverify.indexOf("File");
		System.out.println("Initial File index: "+ initialfileindex);
		System.out.println("After File index" + latestfileindex);
		int flag2=1;
		if (latestfileindex == initialfileindex || latestfileindex < initialfileindex) {
			flag2=0;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : File index is updated when Configure Columns is clicked again.", 1, "EQ", flag2, 1);
		/**
		 * Click on Restore Defaults button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J134", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		/**
		 * Click on Configure Columns Icon initially to restore defaults columns.
		 */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
					&& null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
				TLM.accessTLM().addReport(
						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement initialPopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		/**
		 * Click on Restore Defaults button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", initialPopup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
	}
}