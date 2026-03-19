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

public class POS_GUI_AG110 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that [Rating] should be shown properly in PDF report.-in unicode characters.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG110");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_AG110(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG110.",	1);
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
		
		File rml_File = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		Map<Integer, Map<String, String>> data = RMLParser.accessRMLParser().parseReportRatingComments(rml_File);

		ArrayList<String> userArr = new ArrayList<String>();
		userArr.add("viewer");userArr.add("Administrator");userArr.add("User");userArr.add("Test Plan Manager");
		
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG110 ] :  Report Comments shown with following column :-a)#(Serial Number) b)Comment Saved At d)User...", 1, "EQ",
				data.get(1).keySet().toString().contains("[#, Rating, Comment, User]")? 1 : 0 , 1);
		
		for (int i = 1; i < data.size()+1; i++) {
		    Map<String, String> row = data.get(i);
		    System.out.println(row.get("User"));
		    System.out.println(row.get("Comment"));
		    System.out.println(row.get("Rating"));
		    TLM.accessTLM().addReport(
					" [ POS_GUI_AG110 ] :  Report Comments added by Administrator , Test Plan Manager, User , Viewer login...", 1, "EQ", row.get("Comment").contains("ÅªÇªÉâ«ß£¥«¹«§ªç축해요")? 1 : 0, 1);
		    TLM.accessTLM().addReport(
					" [ POS_GUI_AG110 ] :  Report Comments added by Administrator , Test Plan Manager, User , Viewer login...", 1, "EQ", row.get("Rating").contains("4")? 1 : 0, 1);
		    TLM.accessTLM().addReport(
					" [ POS_GUI_AG110 ] :  Report Comments added by Administrator , Test Plan Manager, User , Viewer login...", 1, "EQ", userArr.contains(row.get("User"))? 1 : 0, 1);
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
		/* Add Report comment */
		/* 3. Click on start review
		4. Click “Add report comment”
		5. Add some comment tab and click on finish review
		*/
		VerificationReport.accessVerificationReport().addReportComment("ÅªÇªÉâ«ß£¥«¹«§ªç축해요", "4");
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG110.",1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
     }


}
