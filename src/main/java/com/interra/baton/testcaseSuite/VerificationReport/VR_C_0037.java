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

public class VR_C_0037 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the SMPTE timecode against the error is displayed correctly..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0037");
		attributeMap.put("SVN_REVISION","71927");	
	}
	public VR_C_0037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0037.",1);
		ReportTemplates.accessReportTemplates().addNewReportTemplate("New template 195");
		ReportTemplates.accessReportTemplates().openReportTemplate("New template 195");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		ArrayList<String> List1 = new ArrayList<String>();
		List.add("End TimeCode");
		List.add("Start TimeCode");		
		insidemap.put("Current Columns",List);
		List1.add("SMPTE hh:mm:ss:frame");
		insidemap.put("Time Code Format",List1);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("New template 195", map); 
		
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/POS_GUI_R191.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(3);
		/** Schedule File. */	
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("POS_GUI_R191");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/BatonDemoStreams/Launch/Demo1_color_blackb_blackf-freeze-silence-tone/"
				+ "Launch_color_blackb_blackf-freeze-silence-tone.vob");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				e2.printStackTrace();
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Launch_color_blackb_blackf-freeze-silence-tone.vob");
		VerificationReport.accessVerificationReport().configureReportDisplay("New template 195");
		
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("AC3 Audio (ID=128)");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Data is as follows :"+data2, 1);
		int result = 0;
		if(data2.get("AC3 Audio (ID=128)").get("2").get("synopsis").equals("The Room Type of the AC3 audio does not match the specified criteria.")){
			if(data2.get("AC3 Audio (ID=128)").get("2").get("selectedStartTimeCode").equals("00:00:00:00")){
				result = 1 ;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Start and End column display the timecode in SMPTE format (hh:mm:ss:frame) correctly.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);	
	}
		
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0037 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export3 = new Vector();
		export3.addElement("POS_GUI_R191");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export3);
			}catch(Exception e){
				e.printStackTrace();
				}
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("New template 195");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}
