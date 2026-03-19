package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0036 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Start and End column display the timecode in hh:mm:ss:ms correctly....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0036");
		attributeMap.put("SVN_REVISION","72058");	
	}
	public VR_C_0036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_R1094.", 1);
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("hh:mm:ss:msec");
		insidemap.put("Time Code Format",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
	
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/StripeErrorStreams"
				+ "/GeneratedStreams/Tom_AllQualityErr.m2v");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/**3.After stream is scheduled successfully,open its Verification Report.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Tom_AllQualityErr.m2v");
		HashMap<String,HashMap<String,HashMap<String,String>>> data_afterReportEdit = VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video");
		
		System.out.println(data_afterReportEdit);
		int flag1 = 0;
		
		for(String key : data_afterReportEdit.get("MPEG2 Video").keySet()){
			try{
				if( data_afterReportEdit.get("MPEG2 Video").get(key).get("selectedStartTimeCode").equals("00:00:23:440") 
						&& data_afterReportEdit.get("MPEG2 Video").get(key).get("duration").equals("00:00:03:520")
						&& data_afterReportEdit.get("MPEG2 Video").get(key).get("selectedEndTimeCode").equals("00:00:26:920")){ 
					flag1 ++;
					break;
				}
			}catch(Exception e){
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] :Verifed that the Start and End column display the timecode in SMPTE format (hh:mm:ss:frame) correctly  button ",1,"EQ",flag1, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);		 
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0036 ..... ",1); 
		 /**  Delete Task. */
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			try{
				AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
			}
     }
}
