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

public class VR_A_0383 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that newly created report template in unicode are also "
				+ "displayed in the dropdown for configure report display and VR is changed according to the settings done.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0383");
		attributeMap.put("SVN_REVISION","72848");	
	}
	public VR_A_0383 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0383.",1);
		/** Copy report Template. **/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "뮻호뮻호  뮻호뮻호", "okButton");
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/Mpeg2TPTStreams/NTV 722000 03-28 22-06-42.ts");	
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
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("NTV 722000 03-28 22-06-42.ts");
		VerificationReport.accessVerificationReport().configureReportDisplay("뮻호뮻호  뮻호뮻호");
		/** Validate the data. **/
		HashMap<String,HashMap<String,HashMap<String,String>>> data = VerificationReport.accessVerificationReport().getAllErrors();
		System.out.println(data);
		if(data.keySet().contains("MPEG2 Transport")  && data.keySet().contains("MPEG4 Audio (AAC) (ID=640)")  &&
				data.keySet().contains("H264 Video (ID=512)")  && data.keySet().size()==3){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  newly created report template are also displayed in the "
				+ "dropdown for configure report display and VR is changed according to the settings done.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  newly created report template are also displayed in the "
				+ "dropdown for configure report display and VR is changed according to the settings done.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0383.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		ArrayList<String> array = new ArrayList<String>();
		 array.add("뮻호뮻호  뮻호뮻호");
    	 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}

