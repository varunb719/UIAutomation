package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J247 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that, a flag ignore_flag_changed_by=Admin is "
				+ "added up if a single error in stream node is audited for the error>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J247");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_J247 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J247.",1);
		/** Schedule a file.  **/
		Object TaskReport1 = null ;
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
//		/*******************************************************************/
		try {
			TaskReport1 = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
//		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Get task report. **/
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement(TaskReport1.toString());
		try{
			TaskReport = AdminBaton.execute("Tasks.report", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Validate it. **/
		if(TaskReport.toString().contains("ignore_flag_changed_by")){ // This flag should not found till we we ignore any error.
			TLM.accessTLM().addReport("[REPORT | Testcase] : ignore_flag not found in report. ",1,"EQ",0,1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] ignore_flag not found in report.: ",1,"EQ",1,1);
			}
		System.out.println("Task report initially : "+TaskReport.toString());
		/** Ignore one Error. **/
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "Picture Data was found to be incomplete.");
		data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data1.put("ignore", "yes");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		Browser.getBrowserInstance().delay(6);
		/** Get task report. **/
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement(TaskReport1.toString());
		try{
			TaskReport2 = AdminBaton.execute("Tasks.report", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Validate it. **/
		if(TaskReport2.toString().contains("ignore_flag_changed_by")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : ignore_flag not found in report. ",1,"EQ",1,1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] ignore_flag not found in report.: ",1,"EQ",0,1);
			}
		System.out.println("Task report finally : "+TaskReport2.toString());
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J247.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
