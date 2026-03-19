package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0087 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","User can see report comment given by other user in audit Trail tab.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0087");
		attributeMap.put("SVN_REVISION","72734");	
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0087 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0087",	1);
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 
		VerificationReport.accessVerificationReport().addReportComment("my comment" , "4");
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
		/** To logout and login with viewer. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("viewer","viewer", 1);

        /** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println(validate1);
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			if(validate1.get("1").get("Comment").contains("Report rating of 4 is given by Anonymous and added comment as: my comment")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}else{
			if(validate1.get("1").get("Comment").contains("Report rating of 4 is given by Administrator and added comment as: my comment")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}
		
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Both ignored and restored errors successfully found .... ", 1, "EQ", 1, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0087.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
	}
}