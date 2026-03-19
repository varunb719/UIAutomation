package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J295_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the “Save Reports” button is appearing on the Search Tasks page page when the user selects more than one file and the Files are schedules via Smart Folder.");
		attributeMap.put("JIRA_ID", "BTN-21014");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J295_1");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J295_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J295_1.", 1);
		/**
		 * Delete all the previous smart folders.
		 */
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+ "TestStreams"+File.separator+"MP3"+File.separator+"ABC.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+ "TestStreams"+File.separator+"MP3"+File.separator+"abc.h264";
		String path=SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+File.separator+ "WatchDump"+File.separator+"watch_2";
		String smartpath=SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump"+"/watch_2";
		/**
		 * Delete all files present in the folder watch_2.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		/**
		 * Register a smart folder.
		 */
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(smartpath);
		/**
		 * Copy files to Smart Folder.
		 */
		SuiteUtility.accessSuiteUtility().filecopy(Path1, path);
		SuiteUtility.accessSuiteUtility().filecopy(Path2, path);
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Global Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,smartpath,"Pre QC");
		/**
		 * Resume Watching for Smart Folder.
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(smartpath);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 2 && list.contains("ABC.mxf") && list.contains("abc.h264")) {
			TLM.accessTLM().addReport(" [Report:executeTestcase ] : Correct files has been scheduled.", 1, "EQ", 1, 1);

		} else {
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct files has been scheduled.  " + list + ".", 1,
					"EQ", 0, 1);
		}
		/**
		 * Wait for the tasks to get complete.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		/**
		 * Refresh the browser.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Navigate to search Column.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Search menu item.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Search Button.
		 */
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Master Checkbox to select both the files.
		 */
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Master checkbox to select both the files. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),1);
		/**
		 * Click on Save Reports Button.
		 */
		int labeldisplayed =0, flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("saveReportsText") && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))) {
				if(elem.isDisplayed()) {
					labeldisplayed =1;
				}
				if (elem.isEnabled()) {
					flag=1;
				}
				if(labeldisplayed ==1 && flag ==1) {
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Save Reports Button is displayed and enabled when files scheduled via Smart Folder. ", 1, "EQ", (labeldisplayed==1 && flag ==1)?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J295_1", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Delete the created Smart Folder.
		 */
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}
}