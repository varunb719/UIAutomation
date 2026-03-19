package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG108 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that \"Error Comments\" should be shown properly in PDF report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG108");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_AG108(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG108.",	1);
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
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
    	String desc = "The chroma format of the video is 4:2:2.Specified criteria: Report as Serious if 'Chroma Format' is not 4:2:0.Comments'viewer' : New Comment'User' : New Comment'Test Plan Manager' : New Comment'Administrator' : New Comment";
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println(contentDetails);
		
		int flag = 0;
		System.out.println(contentDetails.get("5. MPEG2 Video (ID=2,Parent=2)__Video Description Errors"));
		if (contentDetails.get("5. MPEG2 Video (ID=2,Parent=2)__Video Description Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("5. MPEG2 Video (ID=2,Parent=2)__Video Description Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	if(map.get("Description").equals(desc)) {
	            		flag++;
	            		break;
	            	}
	            }
	        }
	    }
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG108 ] : error description should is showing with all users comment  ...", 1, "EQ",  flag, 1);
		int checkFlag = 0;
		if (contentDetails.get("5. MPEG2 Video (ID=2,Parent=2)__Conformance Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("5. MPEG2 Video (ID=2,Parent=2)__Conformance Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	if(map.get("Description").equals("Data for 4802 macroblocks out of the total 8160 macroblocks was not present for the picture.")) {
	            		checkFlag++;
	            		break;
	            	}
	            }
	        }
	    }
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG108 ] : error conformance error is shoing in PDF report   ...", 1, "EQ", checkFlag, 1);
		
		
	}
	
	
	public void ReportComment(String user, String AddedByOnVR) {
		master.UI_REST = "UI";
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
		data1.put("comment", "New Comment");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		
		if(user.equals("admin")) {
			/** Ignore error and add comment. **/
			data1 = new HashMap<String,String>(); 
			data1.put("synopsis", "Picture Data was found to be incomplete.");
			data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
			data1.put("ignore", "yes");
			VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		}
		
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG108.",1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
     }


}
