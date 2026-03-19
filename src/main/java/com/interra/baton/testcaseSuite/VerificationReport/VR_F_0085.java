package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0085 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","User can see errors ignored by other user in audit Trail tab..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0085, VR_F_0086 , VR_F_0088");
		attributeMap.put("SVN_REVISION","72734");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0085 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0085.",	1);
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
		
		/** To logout and login with viewer. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("planner","planner", 1);
        TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(5);
		
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		/** Ignore error and add comment. **/
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data1.put("ignore", "yes");
		data1.put("comment", "New Comment");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
				
		/** Restore Error. **/
		HashMap<String,String> data2 = new HashMap<String,String>(); 
		data2.put("synopsis", "Picture Data was found to be incomplete.");
		data2.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data2.put("restore", "yes");
		data2.put("comment", "comment for restored");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data2);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		/** To logout and login with viewer. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("viewer","viewer", 1);
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(5);

        /** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		/** Validate through audit trail. **/
		int flag = 0;
		HashMap<String , HashMap<String , String >> validate2 =
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println("::::::::::::::::::::: " + validate2);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Test Plan Manager");
		if(validate2.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\""))){
//		if(validate2.get("1").get("Comment").equals("1 error(s) ignored by Test Plan Manager")){
			flag++;
		}
		if(validate2.get("2").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Comment added on %(errors)s error(s) by %(user)s\""))){
//		if(validate2.get("2").get("Comment").equals("Comment added on 1 error(s) by Test Plan Manager")){
			flag++;
		} 
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Both ignored and restored errors successfully found .... ", 1, "EQ", ( flag == 2 ) ? 1 : 0, 1);
		/** Close VR.**/ 
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0085.", 1);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
	}
}