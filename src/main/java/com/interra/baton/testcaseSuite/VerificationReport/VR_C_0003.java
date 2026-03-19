package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0003 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that verification report contains as many error description as much as the stream has Errors.>");
		attributeMap.put("JIRA_ID", "BTN-26085");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0003");
		attributeMap.put("SVN_REVISION","72996");	
	}
	public VR_C_0003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0003",	1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TreeMap<String, TreeMap<String, String>> data1 = 
				MonitorTask.accessMonitorTask().getReportPreviewInfo("trailer.gxf","File Info");
		 
		String result = data1.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("Result"));
		System.out.println("result : " + result);
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("Failure")+" ("+SuiteUtility.accessSuiteUtility().
				 getValue("File has")+"7  "+SuiteUtility.accessSuiteUtility().getValue("errors")+", 0 "+SuiteUtility.accessSuiteUtility().getValue("warnings"));
		if(result.contains(SuiteUtility.accessSuiteUtility().getValue("Failure")+" ("+SuiteUtility.accessSuiteUtility().
				 getValue("File has")+" 7 "+SuiteUtility.accessSuiteUtility().getValue("errors")+", 0 "+SuiteUtility.accessSuiteUtility().getValue("warnings")+")")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview  contains as many error description as much as the stream has Errors",1,"EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview  contains as many error description as much as the stream has Errors. Result : " + result,1,"EQ",0,1);
		}
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("trailer.gxf");
		 Browser.getBrowserInstance().delay(2);
		 VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("trailer.gxf");
		 System.out.println(data2);
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Task");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "7");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "0");
		 String result1 = data2.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim());
		 /** spanish **/
//		 result1 : Fracaso (File has 7 errors, 0 advertencias)
//		 Fracaso (File has ${errors} errors, 0 advertencias)
		 System.out.println("result1 : " +result1);
		 System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Failure\"")+" ("+SuiteUtility.accessSuiteUtility().
				 getValue("\"File has %(errors)s errors\"")+", "+SuiteUtility.accessSuiteUtility().
				 getValue("\"%(warnings)s warnings\"")+")");
		 if(result1.equals(SuiteUtility.accessSuiteUtility().getValue("\"Failure\"")+" ("+SuiteUtility.accessSuiteUtility().
				 getValue("\"File has %(errors)s errors\"")+", "+SuiteUtility.accessSuiteUtility().
				 getValue("\"%(warnings)s warnings\"")+")")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report contains as many error description as much as the stream has Errors",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report contains as many error description as much as the stream has Errors",1,"EQ",0,1);
			}
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0003.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
