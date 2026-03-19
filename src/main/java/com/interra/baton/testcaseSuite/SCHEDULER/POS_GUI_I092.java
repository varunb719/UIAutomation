package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I092 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<'Verify that DID SDID pair is being reported if file is scheduled from FTP location for GXF,LXF files.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I092");
		attributeMap.put("SVN_REVISION","70947");
	}

	public POS_GUI_I092(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I092.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Import testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" 
		+ File.separator + "TestPlan" + File.separator + "POS_GUI_I92 DID SDID 1.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(10);
		String FilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String FilePath2 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/WatchDump/watch_1";
		/** Copy file. **/
		SuiteUtility.accessSuiteUtility().filecopy(FilePath + "/GXFStreams/Fox/afd_cc_test_30s.gxf", FilePath2);  
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "WatchDump/watch_1/afd_cc_test_30s.gxf","POS_GUI_I92 DID SDID 1", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("afd_cc_test_30s.gxf");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())){
///			The number of audio track(s) are 2. Specified criteria: Report as Serious if 'Audio Tracks Count' is not 1.
			if(elem.getText().contains("The number of audio track(s) are") ){ 
				flag = 1 ;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Baton would schedule the files from FTP content location." ,1,"EQ",flag, 1);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/*************************************************************************************************/
		/** Import testplan. **/
		Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" 
		+ File.separator + "TestPlan" + File.separator + "POS_GUI_I92 DID SDID 2.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(10);
		String SecFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String SecFilePath2 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/WatchDump/watch_1";
		/** Copy file. **/
		SuiteUtility.accessSuiteUtility().filecopy(SecFilePath + "/LXFStreams/PBS/1121999HR.lxf", SecFilePath2);  
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "WatchDump/watch_1/1121999HR.lxf","POS_GUI_I92 DID SDID 2", "Normal");
		Browser.getBrowserInstance().delay(10);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata2 = VerificationReport.accessVerificationReport().openVRInNewWindow("1121999HR.lxf");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int flag2 = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())){
//			/ The DID SDID pair (0x40,0x0a) is not detected in the stream.
//			System.out.println(elem.getText());
			if(elem.getText().contains("The DID SDID pair (0x40,0x0a) is not detected in the stream.")){ 
				flag2 = 1 ;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Baton would schedule the files from FTP content location." ,1,"EQ",flag2, 1);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);
		}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I092.",1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_I92 DID SDID 1");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_I92 DID SDID 2");
		String path2 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2);

	}
	
}
