package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0034 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Start and End column display the timecode in frame index correctly...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0034,VR_C_0043");
		attributeMap.put("SVN_REVISION","71927");	
	}
	public VR_C_0034(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0034.",1);
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/Testcase POS_GUI_R0179.xml";
		
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		ReportTemplates.accessReportTemplates().addNewReportTemplate("New template 183");
		ReportTemplates.accessReportTemplates().openReportTemplate("New template 183");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		ArrayList<String> List1 = new ArrayList<String>();
		List.add("End TimeCode");
		List.add("Start TimeCode");		
		insidemap.put("Current Columns",List);
		List1.add("Frame Index");
		insidemap.put("Time Code Format",List1);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("New template 183", map); 
		/** Schedule File. */	
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Testcase POS_GUI_R0179");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/StripeErrorStreams/GeneratedStreams/Tom_AllQualityErr.m2v");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				e2.printStackTrace();
				}
		/**3.After stream is scheduled successfully,open its Verification Report.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Tom_AllQualityErr.m2v");
		VerificationReport.accessVerificationReport().configureReportDisplay("New template 183");
		
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video",0);
		System.out.println(data2);
		int result = 0;
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(Type)s", "Bottom Bar");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(Min)s", "null");
		System.out.println((data2.get("MPEG2 Video").get("1").get("description")));
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"%(Type)s width is in the range %(Min)s - %(Max)s, starting at %(starttimecode)s for a duration of %(duration)s.\"").split("null")[0]);
		if(data2.get("MPEG2 Video").get("1").get("description").contains(SuiteUtility.accessSuiteUtility().getValue("\"%(Type)s width is in the range %(Min)s - %(Max)s, starting at %(starttimecode)s for a duration of %(duration)s.\"").split("null")[0])){
//		if(data2.get("MPEG2 Video").get("1").get("description").contains("Bottom Bar width is in the range")){
			if(data2.get("MPEG2 Video").get("1").get("selectedEndTimeCode").equals("64")){
				result = 1 ;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Result after review is shown in Task Details.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);	
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0034 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export3 = new Vector();
		export3.addElement("Testcase POS_GUI_R0179");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export3);
			}catch(Exception e){
				e.printStackTrace();
				}
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("New template 183");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}
