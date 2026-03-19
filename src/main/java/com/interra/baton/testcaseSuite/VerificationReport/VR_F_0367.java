package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0367 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that info Related to Report review would be logged in Baton Logs if Review of Eyeball QC checks is done");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0367");
		
	}
	public VR_F_0367 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

	public final void executeTestcase(){
		
		 TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0367",	1);
		 
		 ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "Copy Detailed Report VR_F_0367",
					"okButton");
			ReportTemplates.accessReportTemplates().openReportTemplate("Copy Detailed Report VR_F_0367");
			TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
			TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
			ArrayList<String> List1 = new ArrayList<String>();
			List1.add("hh:mm:ss:msec");
			insidemap.put("Time Code Format", List1);
			map.put("Errors", insidemap);
			ReportTemplates.accessReportTemplates().EditReportTemplate("Copy Detailed Report VR_F_0367", map);
		
		 Testplan.accessTestplan().copyTestPlanUsingAPI("Disabled_Formats_Global Testplan","VR_F_0367");
		 Testplan.accessTestplan().openTestplan("VR_F_0367");
		 Testplan.accessTestplan().selectTestplanSection("Audio");
		 /** Select check and log  **/
		 HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		 ArrayList<String> value = new ArrayList<String>();
		 value.add("Log");
		 map1.put("AV Sync", value);
		 Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
		
			
		 
		HashMap<String, ArrayList<String>> map2 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value1 = new ArrayList<String>();
		value1.add("Log");
		map2.put("Aspect Ratio", value1);
		 Testplan.accessTestplan().selectFeturesLogAndCheck(map2);
		 Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		 Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf","VR_F_0367","null");
		 String path =  SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf";
//				 + "/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd";
//		 Folders.accessFolders().scheduleTask(path, "VR_F_0367", "null");
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		 Browser.getBrowserInstance().delay(5);
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");
		 /** Add Eye ball QC Error. **/
		 
		 VerificationReport.accessVerificationReport().configureReportDisplay("Copy Detailed Report VR_F_0367");
			Browser.getBrowserInstance().delay(3);
			
		 Map<String, Map<String, String>> Data = new HashMap<String, Map<String, String>>();
		 Map<String, String> map7 = new HashMap<String, String>();
		 map7.put("Start Time:", "00:00:00:040");
		 map7.put("End Time:", "00:00:00:080");
		 map7.put("Severity:", "Warning");
		 map7.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map7.put("Description:", "Error for Mpeg");
		 map7.put("Comment:", "Comment for Mpeg");
		 Data.put("AV Sync", map7);
		 VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		 
		 /** Add Eye ball QC Error. **/
		 Map<String, Map<String, String>> Data1 = new HashMap<String, Map<String, String>>();
		 Map<String, String> map8 = new HashMap<String, String>();
		 map8.put("Start Time:", "00:00:00:040");
		 map8.put("End Time:", "00:00:00:080");
		 map8.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map8.put("Description:", "Error for Mpeg");
		 map8.put("Comment:", "Comment for Mpeg");
		 Data1.put("Aspect Ratio", map8);
		 VerificationReport.accessVerificationReport().addEyeBallQCReview(Data1);
		 
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Validation Point : no error. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Detailed Report VR_F_0367");
		map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		insidemap = new TreeMap<String, ArrayList<String>>();
		List1 = new ArrayList<String>();
		List1.add("SMPTE hh:mm:ss:frame");
		insidemap.put("Time Code Format", List1);
		map.put("Errors", insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Copy Detailed Report VR_F_0367", map);
		
		String TAskID = RestApiCaller.accessRestApiCaller().getIdOftask(path, null);
		
		System.out.println("TAskID " + TAskID);
		String taskId = TAskID;

		String search = "[task::"+TAskID+"]: A new error was added by Administrator";
		
		boolean found = SuiteUtility.accessSuiteUtility().searchFromBottom("C:\\Baton\\api_server\\var\\logs\\Baton.log", search);
	
		TLM.accessTLM().addReport(" [ REPORT | Testcase | VR_F_0367 ] : Api Server log discplayed eyeball review at error level  ",1,"EQ",  found?1:0 , 1);
				 
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  try {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0367",1); 
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_F_0367", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy Detailed Report VR_F_0367", null);
			}catch(Exception e){
				e.printStackTrace();
			}

     }
	  
}

