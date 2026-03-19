package com.interra.baton.testcaseSuite.Monitor;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J382 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Action Details column can be added/removed from Configure Columns.");
		attributeMap.put("JIRA_ID", "BTN-32853");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J382, POS_GUI_J381, POS_GUI_J379");
		attributeMap.put("SVN_REVISION", "92649");
	}

	public POS_GUI_J382(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J382, POS_GUI_J379.", 1);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
		/*** POS_GUI_J379 Code ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");  
		String Action = "With file" ; 
		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QWarning", "ON");
		Actionmap.put("QAction", "Copy file to");
		Actionmap.put("QFileLocation", Path + "quar_1");
		Actionmap.put("SaveReport", "ON");
		Actionmap.put("Formats", "PDF,XML,XLS,BVR");
		Actionmap.put("Templates", "Detailed Report");
		Actionmap.put("Criteria", "Always");
		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();
		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);
		/** Wait till file get completed. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/*** POS_GUI_J382 Code ***/
		
		/**Click on configure Columns**/
		MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
		Browser.getBrowserInstance().delay(10);
		/**Select column from available and move to current**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
					for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						if (ele.getTagName().equals("p") && ele.getText().trim().contains("Actions Details")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
									"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
							/**
							 * Click on the arrow button to move selected column to the current
							 * column list.
							 */
							popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
							for (WebElement element : ElementParser.accessParser().getListOfElements("div", popup)) {
//								if (element.isDisplayed() && null != element.getAttribute("src")
//										&& element.getAttribute("src").contains("next_orange.png")) {
								if (element.getAttribute("class").contains("task_right_move")) {
									TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
											WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
									break outer;
								}
							}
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
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[contains(text(),'Actions Details')]"));
		TLM.accessTLM().addReport("[MESS | executeTestcase] :Attribute Actions Details has been added ", 1, "EQ", ele.getText().contains("Actions Details")?1:0, 1);
		/*** POS_GUI_J379 Validation Point ***/
		Browser.getBrowserInstance().delay(10);
		HashMap<Integer, ArrayList<String>> map = MonitorTask.accessMonitorTask().getActionDetailData("10 minutes.mxf");
		int count = 0;
		for(Map.Entry<Integer, ArrayList<String>> entry : map.entrySet()) {
			ArrayList<String> str = entry.getValue();
			for(String itr: str) {
				if(itr.equals("1") || itr.equals("qc") || itr.equals("Test plan: Material eXchange Format (MXF) Test Plan")) {
					count++;
				}
			}
			
		}
		System.out.println(map);
		TLM.accessTLM().addReport("[Report : Validation ] Action details are shown properly ", 1, "EQ", count, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J382,POS_GUI_J379 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
		/***** Deleting 'Actions Details' from table *******/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
		
		MonitorTask.accessMonitorTask().restoreDefaults();
	//	Browser.getBrowserInstance().delay(2);
		//WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Restore Defaults Button.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
//			if (null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
//					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
		Browser.getBrowserInstance().delay(2);
		List<WebElement>Lele = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[contains(text(),'Actions Details')]"));
		TLM.accessTLM().addReport("[MESS | executeTestcase] :Attribute Actions Details has been removed from Table", 1, "EQ", Lele.size(),0);
	}
}