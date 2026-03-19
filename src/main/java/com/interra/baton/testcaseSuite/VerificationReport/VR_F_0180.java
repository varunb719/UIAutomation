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
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0180 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that post QC action is not executed on clicking Not Now option on the pop-up>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0180, VR_F_0181");
		attributeMap.put("SVN_REVISION", "73780");
	}

	public VR_F_0180(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0180, POS_GUI_R1074", 1);
		/**
		 * Delete the files at the destination
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "CopyPREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		//
		/**
		 * Now Click on Resume watching
		 */
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MXFStreams/10 minutes.mxf", path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		Browser.getBrowserInstance().delay(20);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if (list.size() == 1 && list.get(0).equals("10 minutes.mxf")) {
			this.objBrowser.objTLM.addReport(
					" [REPORT | TESTCASE] : File is scheduled through smart folder..................", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder......", 1,
					"EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		 int count = 0, flag = 0;;
			while(count<5){
				
				List<String> originlist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				if(originlist.size()==1){
			    	if(movelist.size() ==1 && movelist.contains("10 minutes.mxf") ){
			    		flag= 1;
			    		break;
			    	}
			    	
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : move operation is working fine....."
	  						 + " .. ", 1, "EQ", flag, 1);
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(4);

		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");
		this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Found", 1, "EQ",elem != null ? 1 : 0, 1);
	
		VerificationReport.accessVerificationReport().ReRunPostQCActions("Cancel");
		WebElement elem_afterclosingbaton = SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");
		this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up NOt found after clicking on cancel button", 1, "EQ",elem_afterclosingbaton== null ? 1 : 0, 1);
	
		VerificationReport.accessVerificationReport().reviewButtonAction("Re-Run Post QC Actions");
		Browser.getBrowserInstance().delay(5);
//		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
//	if(s.equals("Re execution of post QC actions has been initiated."))
//	{
//		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Baton Application throws message when user re run the post qc actions ",1,"EQ",1,1);					
//	}
//	else{
//		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Baton Application throws message when user re run the post qc actions ",1,"EQ",0,1);
//	}
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	Browser.getBrowserInstance().delay(20);
	/** Verify That Post Qc action executed again**/
	 int flag_afterRerunPostQC = 0;
	 count=0;
		while (count < 5) {
			List<String> originlist = new ArrayList<String>();
			List<String> movelist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			movelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			if (originlist.size() == 1) {
				if (movelist.size() == 1 && movelist.contains("10 minutes.mxf")) {
					flag_afterRerunPostQC = 1;
					break;
				}
				else {
					return;
				}

			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
	 this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : MOve operation is working fine after Re run of the post Qc actions through VR....."
						 + " .. ", 1, "EQ", flag_afterRerunPostQC, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0180,POS_GUI_R1074 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}