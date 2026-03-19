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
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;



public class POS_GUI_S0280 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that File Size of Stream is Correct>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0280");
		attributeMap.put("SVN_REVISION","67051");	
	}
	
	public POS_GUI_S0280(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0280 ..... ",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator+"GXFStreams"+File.separator+"Astral"+File.separator+"HD056849.gxf";
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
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
     	SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
     	TreeMap<String, TreeMap<String,String>> map= new TreeMap<String, TreeMap<String,String>>();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("HD056849.gxf", "File Info");
		System.out.println("The value under map "+map);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("HD056849.gxf");
     	TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("HD056849.gxf");
     	System.out.println("The value Sumaary data map "+Summarydetails);
     	if(Summarydetails.get("File Size").replace(",", "").equals("562.60 MB (589931952 bytes)") && Summarydetails.get("File Size").equals(map.get("File Info").get("File Size"))){
			TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0280 ] : Verify that File Size of Stream is Correct",1,"EQ",1, 1);
     	}
     	else{
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0280 ] : Verify that File Size of Stream is Correct",1,"EQ",0, 1);
     	}
     	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
        
}
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0280 ..... ",1);
		MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
     }
}


