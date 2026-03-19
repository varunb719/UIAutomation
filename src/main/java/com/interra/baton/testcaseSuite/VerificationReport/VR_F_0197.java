package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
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
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0197 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify Baton Admin should be able to filter Manually Added Errors in Audit Trail tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0197,VR_F_0198,VR_F_0199,VR_F_0221");
		attributeMap.put("SVN_REVISION","72734");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0197 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0197.",	1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Dropout");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "00:00:00:04");
		map.put("End Time:", "00:00:00:08");
		map.put("Synopsis:", "The check specified on the Audio Content Type for AAC audio failed.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");
		VerificationReport.accessVerificationReport().addManualError("BWF Audio (ID=3,Parent=2)", map);
		
		/** Validate through audit trail. **/
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "Eyeball QC Errors");
		System.out.println(validate1);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"A new error was added by %(user)s\""))){
//		if(validate1.get("1").get("Comment").equals("A new error was added by Administrator")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : audit trail should not be available if user has never "
					+ "submitted a review.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : audit trail should not be available if user has never "
					+ "submitted a review.",1,"EQ",0, 1);
		}
		/*******************************************************************************/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		HashMap<String , HashMap<String , String >> validate2 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "Eyeball QC Errors");
		System.out.println(validate2);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		if(validate2.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"A new error was added by %(user)s\""))){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : audit trail should not be available if user has never "
					+ "submitted a review.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : audit trail should not be available if user has never "
					+ "submitted a review.",1,"EQ",0, 1);
		}
		/*******************************************************************************/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		HashMap<String , HashMap<String , String >> validate3 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "Eyeball QC Errors");
		System.out.println(validate3);
		if(validate3.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"A new error was added by %(user)s\""))){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : audit trail should not be available if user has never "
					+ "submitted a review.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : audit trail should not be available if user has never "
					+ "submitted a review.",1,"EQ",0, 1);
		}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0197.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
     }
}

