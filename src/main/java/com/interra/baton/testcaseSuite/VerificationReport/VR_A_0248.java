package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0248 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton is able to scheudle ISO format file with all log-check enabled "
				+ "L3 Testplan in Quad Core mode-For Stream named in Unicode characters>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0248");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0248 (Browser browser) {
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
	
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0248.",1);
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/"
				+ "StreamsforPriorityRegression/v5.0_streams/ISO/DVD_1_Audio.iso",path1);
		File newFile = new File(path1 + "/ë®»í˜¸ë®»í");
		File Filename = new File(path1 + "/DVD_1_Audio.iso");
		if(Filename.renameTo(newFile)){
			System.out.println("File get rename by File.");
			}else{
				System.out.println("File get rename by File.");
				}
		/**  Schedule file. **/
		Folders.accessFolders().scheduleTask(path1 + "/ë®»í˜¸ë®»í", "Global Test Plan", "null");
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("ë®»í˜¸ë®»í");
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("ë®»í˜¸ë®»í");
		System.out.println(Summarydetails);
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + Summarydetails ,1);
		 if(Summarydetails.get("Task Result").equals("Failure (File has 1 errors, 0 warnings)")){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",1, 1);
			 }
		 else{
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",0, 1);
			 }
			/** Close VR.**/
			VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0248.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path1); 
	}
}
