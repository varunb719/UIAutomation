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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0084 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that SMPTE timecode is reported for CC errors in VR.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0084, VR_C_0085");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_C_0084(Browser browser) {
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
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0084, POS_GUI_R0461 ..... ",1);
		String FilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/Mpeg2TPTStreams/CC Stream/JDSU/CCEPGV14_170.TRP.ts";
		/** Import testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path + "/VR_C_0084_CC608_CC708.xml");
			}catch(Exception e){
		}
		Browser.getBrowserInstance().delay(30);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0084_CC608_CC708");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Again Schedule a file. **/
		//Clicking on The Checbox which will select all files in the monitor task page
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("CCEPGV14_170.TRP.ts");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]");
		
		System.out.println(data2);
		int flag = 0;
		
		for(String key : data2.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").keySet()){
			if( data2.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("description").contains("CC708")
					&& data2.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("selectedStartTimeCode") != null){
				flag ++;
				
			}
			if(data2.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("description").contains("CC608")
					&& data2.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("selectedStartTimeCode") != null){
				flag ++;
			}
			
			
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :SMPTE timecode is reported for CC errors in VR are shown correctly", 1, "EQ", flag==2 ? 1:0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
		/** POS_GUI_R0461 **/
		
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("hh:mm:ss:msec");
		insidemap.put("Time Code Format",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata_afterReportEdit = VerificationReport.accessVerificationReport().openVRInNewWindow("CCEPGV14_170.TRP.ts");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		HashMap<String,HashMap<String,HashMap<String,String>>> data_afterReportEdit = VerificationReport.accessVerificationReport().getSpecificNodeErrors("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]");
		
		System.out.println(data_afterReportEdit);
		int flag1 = 0;
		
		for(String key : data_afterReportEdit.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").keySet()){
			if( data_afterReportEdit.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("description").contains("CC708")
					&& data_afterReportEdit.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("selectedStartTimeCode") != null){
				flag1 ++;
				
			}
			if(data_afterReportEdit.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("description").contains("CC608")
					&& data_afterReportEdit.get("Closed Caption [MPEG2 Video (ID=33) Closed Caption (ID=1)]").get(key).get("selectedStartTimeCode") != null){
				flag1 ++;
			}
			
			
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :Simple Timecode is reported for CC errors in VR are shown correctly after editing the report", 1, "EQ", flag1==2 ? 1:0, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata_afterReportEdit);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0084, POS_GUI_R0461 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_C_0084_CC608_CC708");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("SMPTE hh:mm:ss:frame");
		insidemap.put("Time Code Format",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
	}
}
