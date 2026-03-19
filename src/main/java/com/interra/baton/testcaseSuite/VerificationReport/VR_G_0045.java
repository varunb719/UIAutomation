package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_G_0045 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error Summary column can move up or down in current columns and same shown in UI.");
		attributeMap.put("JIRA_ID", "BTN-33830");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_G_0045");
		attributeMap.put("SVN_REVISION","95052");	
	}
	public VR_G_0045 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0045",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		Browser.getBrowserInstance().delay(3);
		/**Restore Columns back to default.**/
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
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup1 != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**Click on Restore Defaults button.**/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Open Configure Columns and count how many columns are shifted from available to current.
		 */
		int change =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		 outer :for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().equals("p") && ele.getText().trim().contains("Error Summary")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
						/**
						 * Click on the arrow button to move selected column to the current
						 * column list.
						 */
						for (WebElement element : ElementParser.accessParser().getListOfElements("img", popup)) {
							if (element.isDisplayed() && null != element.getAttribute("src")
									&& element.getAttribute("src").contains("next_orange.png")) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
										WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
								change++;
								break outer;
							}
						}
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
		}
		/**
		 * Click on Apply Button.
		 */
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
		/**
		 * Verify the position of Error Summary on Tasks Page.
		 */
		int FileCol = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("Error Summary");
			if (FileCol > 0) {
				System.out.println("Column initially is :" + FileCol);
				break;
			}
		}
		/**Click on Configure Columns Icon.**/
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
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**Check the position of File on the Popup.**/
		List<String> popupelemlist = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if(elem.getText() != null && !elem.getText().isEmpty()){
				popupelemlist.add(elem.getText());
			}
		}
		/**Click on Up Arrow against Error Summary.**/
		boolean result = false;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("grtext")
					&& elem.getText().equals("Error Summary")) {
				// popup.findElements(By.cssSelector("li[value='Result']")).size();
				result = true;
			}
			/****************************/
			if (result) {
				for (WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(elem)) {
					if (ele.getAttribute("class").equals("movementmakers")) {
						for (WebElement imgelem : ElementParser.accessParser().getListOfElements("img", ele)) {
							if (null != imgelem.getAttribute("src")
									&& imgelem.getAttribute("src").contains("move-top")) {
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on top Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on top Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on top Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								break outer;
							}
						}
					}
				}
			}
			/****************************/
		}
		/***Click on Apply Button.**/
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
		/**Verify the position of Error Summary on Tasks Page.*/
		int FileColAfter = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileColAfter = objTable.getColIdxOfHeader("Error Summary");
			if (FileColAfter > 0) {
				System.out.println("Column after is :" + FileColAfter);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Column Up is working fine. ", 1, "EQ", (FileColAfter < FileCol)?1:0, 1);
		/**Verify the Column down functionality.***/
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
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**Check the position of File on the Popup.**/
		popupelemlist = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if(elem.getText() != null && !elem.getText().isEmpty()){
				popupelemlist.add(elem.getText());
			}
		}
		/**Click on Up Arrow against Error Summary.**/
		result = false;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("grtext")
					&& elem.getText().equals("Error Summary")) {
				// popup.findElements(By.cssSelector("li[value='Result']")).size();
				result = true;
			}
			/****************************/
			if (result) {
				for (WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(elem)) {
					if (ele.getAttribute("class").equals("movementmakers")) {
						for (WebElement imgelem : ElementParser.accessParser().getListOfElements("img", ele)) {
							if (null != imgelem.getAttribute("src")
									&& imgelem.getAttribute("src").contains("move-bottom")) {
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on bottom Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on bottom Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on bottom Arrow Against File . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								break outer;
							}
						}
					}
				}
			}
			/****************************/
		}
		/***Click on Apply Button.**/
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
		/**Verify the position of Error Summary on Tasks Page.*/
		int FileColAfterColumnDown = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileColAfterColumnDown = objTable.getColIdxOfHeader("Error Summary");
			if (FileColAfterColumnDown > 0) {
				System.out.println("Column after after Column Down operation :" + FileColAfterColumnDown);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Column down is working fine. ", 1, "EQ", (FileColAfter < FileColAfterColumnDown)?1:0, 1);
		/**Restore Columns back to default.**/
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
		popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup1 != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**Click on Restore Defaults button.**/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0045",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Restore Columns back to default.**/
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
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup1 != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**Click on Restore Defaults button.**/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
     }
	  
}