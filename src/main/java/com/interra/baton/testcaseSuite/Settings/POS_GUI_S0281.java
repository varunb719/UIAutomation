package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;



public class POS_GUI_S0281 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public HashMap<String,String> attributeMap;
	TreeMap<String, String> map;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Count Displayed in Task Result for Error And Warning is Correct>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0281");
		attributeMap.put("SVN_REVISION","67051");	
	}
	
	public POS_GUI_S0281(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0281 ..... ",1);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator+"MXFStreams"+File.separator+"2232.mxf";
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
//     	SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
     	TreeMap<String, TreeMap<String,String>> map= new TreeMap<String, TreeMap<String,String>>();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("2232.mxf", "File Info");	
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
     	TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("2232.mxf");
     	TLM.accessTLM().addReport(" Summary details value is " + Summarydetails.get("Task Result"),1);
     	TLM.accessTLM().addReport(" Task Info value is  " + map.get("File Info").get("Result"),1);
     	if(Summarydetails.get("Task Result").contains("Failure (File has 3 errors, 0 warnings") && map.get("File Info").get("Result").contains("Failure (File has 3 errors, 0 warnings")){
			TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0281 ] : Verify that File Size of Stream is Correct",1,"EQ",1, 1);
     	}
     	else{
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0281 ] : Verify that File Size of Stream is Correct",1,"EQ",0, 1);
     	}
     	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
        
}
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0281 ..... ",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
     }
}


