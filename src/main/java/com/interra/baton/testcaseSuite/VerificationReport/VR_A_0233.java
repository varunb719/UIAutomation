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

public class VR_A_0233 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can profile any MPEGDash file successfully and can create test plan from it.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0233");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0233 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0233.",1);
		/** Copy all files. **/
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_.mpd",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer__ss.mpd",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_video_Track 1.m4v",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_video_Track 2.m4v",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_video_Track 3.m4v",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_video_Track 4.m4v",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_video_Track 5.m4v",path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer/Trailer_video_Track 6.m4v",path1);
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(path1 + "/Trailer_.mpd");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR . **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Trailer_.mpd");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG Dash");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data 2 : " + data2,1); 
		int result = 0;
		if(data2.get("MPEG Dash").get("1").get("synopsis").contains("[SEN-VU]: AdaptationSet mimeType does not match the restriction")){
			result = 1 ;
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : User can profile any MPEGDash file successfully and can create test plan from it.",1,"EQ",result, 1);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
			}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0233.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path); 
	}
}
