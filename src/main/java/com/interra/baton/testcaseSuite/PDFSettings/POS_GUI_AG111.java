package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG111 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that [Error Comments] should be shown properly in PDF report.-in unicode characters.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG111");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_AG111(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG111.",	1);
		/* Pre-requisite: files should be scheduled */
		/** Schedule a file. **/
		String Path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(Path, "Material eXchange Format (MXF) Test Plan", "none");
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		ReportComment("viewer","viewer");
		ReportComment("user","User");
		ReportComment("planner","Test Plan Manager");
		ReportComment("admin","Administrator");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
    	String desc = "The chroma format of the video is 4:2:2.Specified criteria: Report as Serious if 'Chroma Format' is not 4:2:0.Comments'viewer' : ÅªÇªÉâ«ß£¥«¹«§ªç축해요'User' : ÅªÇªÉâ«ß£¥«¹«§ªç축해요'Test Plan Manager' : ÅªÇªÉâ«ß£¥«¹«§ªç축해요'Administrator' : ÅªÇªÉâ«ß£¥«¹«§ªç축해요";
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println(contentDetails.get("8. MPEG2 Video (ID=2,Parent=2)__Video Description Errors"));
		if (contentDetails.get("8. MPEG2 Video (ID=2,Parent=2)__Video Description Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("8. MPEG2 Video (ID=2,Parent=2)__Video Description Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	System.out.println(map.get("Description"));
	            	TLM.accessTLM().addReport(
	        				" [ POS_GUI_AG111 ] : error description should is showing with all users comment  ...", 1, "EQ", map.get("Description").equals(desc) ? 1: 0, 1);
	            }
	        }
	    }
	}
	
	
	public void ReportComment(String user, String AddedByOnVR) {

		/* 1. Login in Baton with Admin/Planner/User/Viewer */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, user, 1);
		Navigator.navigateTo("TASKS");
				
		/** Starting Review in VR. **/
		Browser.getBrowserInstance().delay(3);
		/* 2. Open VR */
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Ignore error and add comment. **/
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data1.put("comment", "ÅªÇªÉâ«ß£¥«¹«§ªç축해요");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG111.",1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
     }


}
