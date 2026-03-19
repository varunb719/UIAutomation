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

public class VR_F_0025 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can ignore error/restore error from Error description tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_F_0025 , VR_F_0026");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_F_0025 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0025.",	1);
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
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
		/** Validate through audit trail. **/
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println(validate1);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			System.out.println(validate1.get("2").get("Comment"));
			System.out.println(validate1.get("1").get("Comment"));	

			SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Anonymous");
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\""));
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Comment added on %{errors} error(s) by %(user)s\""));
			System.out.println(validate1.get("2").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Comment added on %{errors} error(s) by %(user)s\"").replace("\"", "")));
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\"").replace("\"", "")) && 
					validate1.get("2").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Comment added on %(errors)s error(s) by %(user)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}else{
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\"").replace("\"", "")) && 
					validate1.get("2").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Comment added on %(errors)s error(s) by %(user)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}
		/** Restore Error. **/
		HashMap<String,String> data2 = new HashMap<String,String>(); 
		data2.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		data2.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data2.put("restore", "yes");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data2);
		/** Validate through audit trail. **/
		HashMap<String , HashMap<String , String >> validate2 =
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println(validate2);  
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Anonymous");
			if(validate2.get("3").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) restored by %(user)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
			
		}else{
			if(validate2.get("3").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) restored by %(user)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
			
		}
		
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0025.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

