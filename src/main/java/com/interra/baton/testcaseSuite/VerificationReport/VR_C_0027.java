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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0027 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that after analysis of files having DolbyE Audio,Verification report shows :");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0027");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_C_0027 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0027.",1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/France5/C0006.MXF");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		Map<String, ArrayList<String>> windowdata =  VerificationReport.accessVerificationReport().openVRInNewWindow("C0006.MXF");
		
		HashMap<String,HashMap<String,HashMap<String,String>>> Errorlist = VerificationReport.accessVerificationReport().getSpecificNodeErrors("DolbyE Audio (ID=5,Parent=2)"); 

		System.out.println("ERRORLIST :: " + Errorlist);
		
 		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data =  VerificationReport.accessVerificationReport().getVRInfoData();
		
 		System.out.println(Data);	 
		
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",(null != Errorlist) ? 1 : 0, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	} 
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0027.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}