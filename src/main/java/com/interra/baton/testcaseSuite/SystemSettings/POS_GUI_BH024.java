package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH024 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_BH024: Verify that the File path in Tasks/Search page should Be shown as per the “Level” defined in filed “Show N-path components for File Path in Task grid”.>" +
									"<POS_GUI_BH027: Verify that Complete File path should be visible properly in tool-tip on Tasks/Search page irrespective Of the setting given in Baton System Setting's 'Show N-path components for File Path in Task grid'.>");
		attributeMap.put("JIRA_ID", "BTN-33595");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH24, POS_GUI_BH27");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH024", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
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
		/** Navigate to textbox for 'Delete retained files older than' **/
		/**Set Values as per the test case to validate**/
		WebElement checkboxElement = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show N-path components for File Path in Task grid");
		if(checkboxElement != null && !checkboxElement.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Enabled the checkbox for 'Show N-path components for File Path in Task grid'  ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkboxElement), 1);
			Browser.getBrowserInstance().delay(3);
			if(!checkboxElement.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : ONCE AGAIN  Enabled the checkbox for 'Show N-path components for File Path in Task grid'  ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkboxElement), 1);
				Browser.getBrowserInstance().delay(3);
			}
		}
		/**Navigate to the text box after the 'Show N-path components for File Path in Task grid'**/
		Browser.getBrowserInstance().delay(4);
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Show N-path components for File Path in Task grid", "4",2);
		Browser.getBrowserInstance().delay(3);
		/**Click on Save Button.**/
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
		Browser.getBrowserInstance().delay(5);
		/***Navigate to 'TASKS' and set 'File Path in Configure Columns.'**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("configcomlumns") && elem.getAttribute("title").contains("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Select column from available and move to current**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
					for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						if (ele.getTagName().equals("p") && ele.getText().trim().contains("File Path")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
									"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
							/**
							 * Click on the arrow button to move selected column to the current
							 * column list.
							 */
//							popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//							for (WebElement element : ElementParser.accessParser().getListOfElements("img", popup)) {
//								if (element.isDisplayed() && null != element.getAttribute("src")
//										&& element.getAttribute("src").contains("next_orange.png")) {
//									TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
//											WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
//									break outer;
//								}
//							}
							String xp = "//div[@data-dojo-attach-point='rightClickIcon']//div";
							WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp)));
							Browser.getBrowserInstance().delay(2);
						}
					}
				}
			}
		/**Click on Apply Button**/
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Apply")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		}else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Configure Columns popup does not appear.", 1, "EQ", 1, 0);
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MXFStreams"+ File.separator+"10 minutes.mxf";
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
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		String str = null;
		int tooltip =0;
		/**Validate the File Path Column. It shall Start from Oliver_Data as per the level set initially (4).***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").trim().equals("FilePath")) {
				Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.moveToElement(elem).perform();
				Browser.getBrowserInstance().delay(2);
				tooltip = SuiteUtility.accessSuiteUtility().verifyToolTipText(Path);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File Path Element is found.", 1);
				str = elem.getText().trim(); 
				break;
			}
		}
		if(str.startsWith("Oliver_Data")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : File Path is defined as per the level defined in the check initially. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : File Path is defined as per the level defined in the check initially. ", 1, "EQ", 1, 0);
		}
		
		if(tooltip ==1 ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Complete File path should be visible properly in tool-tip on Tasks. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Complete File path should be visible properly in tool-tip on Tasks. ", 1, "EQ", 1, 0);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH024", 1);
		/**Delete All the scheduled Tasks***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Restore the change in Configure Columns.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Restore Defaults Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
	}
}