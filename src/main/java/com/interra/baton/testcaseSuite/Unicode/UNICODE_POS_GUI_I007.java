package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class UNICODE_POS_GUI_I007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that application schedules the files successfully from  local or Shared or FTP content Location when file  name is in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_I007");
		attributeMap
				.put("SVN_REVISION",
						"71047");
	}

	public UNICODE_POS_GUI_I007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_I007 ..... ",1);
		//SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "//AAC//GeneratedStreams//AACSSR22050//3.aac","////192.168.4.41//BatonGuiAutomation_FTP//BatonDump//WatchDump//watch_1" );
		/**
		 * Scheduling a Task from Shared Location	  
	 	*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"UniCodeMP3"+File.separator+"¥«¹«§.mxf","Audio Test Plan" ,"null");
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();  
		int flag=0;
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
		if(elem.getText().contains("¥«¹«§.mxf")){
			flag=1;
			break;	
			}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file is scheduled through Shared Location....... "
				, 1, "EQ",flag,1);
		
		MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
		flag=0;
		
		/**
		 * Scheduling a Task from FTP Location	  
		 */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams"+"/UniCodeMP3"+"/¥«¹«§.mxf","Audio Test Plan" ,"null");
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();  
		Navigator.navigateTo("TASKS");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
		if(elem.getText().contains("¥«¹«§.mxf")){
			flag=1;
			break;	
			}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file is scheduled through FTP Location....... "
				, 1, "EQ",flag,1);
		
	}
	

	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_I007 ..... ",
						1);

		
		MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
		//Delete The Local Content location
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+File.separator+"WatchDump"+File.separator+"watch_1");
	}

}
