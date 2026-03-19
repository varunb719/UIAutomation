package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0258 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that 2 type of Results will be shown :-"
				+ "a)Tasks Pageb)Report Preview page.-Show Review Results is enabled.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0258");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0258 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0258.",1);
		 /** Open Detailed Report Report Template. **/
		 ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		 /** Enable Show Review Results option for Detailed Report Report Template. **/
		 TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		 TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		 ArrayList<String> List = new ArrayList<String>();
		 List.add("ON");
		 insidemap.put("Show Review Results",List);
		 map.put("Errors",insidemap);
		 ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		 Browser.getBrowserInstance().delay(10);
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		 AddRemove = new TreeMap<String, ArrayList<String>>();
		 ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		 ColumnsToAdd.add("Auto QC Result");
		 AddRemove.put("ADD", ColumnsToAdd);
		 MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		 
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Global Test Plan With all check enable");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()
				 + "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /** Validation Point : no error. **/
		 int flag = 0;
		 TreeMap<String, TreeMap<String,String>> data = MonitorTask.accessMonitorTask().getReportPreviewInfo("black.mpg", "File Info");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data for All Pass : " + data ,1);
		 if( data.get("File Info").get("Result").equals("Failure (File has 25 errors, 1 warnings, 1 infos)") ){
			 flag = 1;
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 2 type of Results will be shown Tasks Page , Report Preview page. For all Pass" ,1,"EQ",flag, 1);
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		 Browser.getBrowserInstance().delay(2);
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 /** Validation Point : no error. **/
		 int flag1 = 0;
		 TreeMap<String, TreeMap<String,String>> data1 = MonitorTask.accessMonitorTask().getReportPreviewInfo("black.mpg", "File Info");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data for All Pass : " + data1 ,1);
		 if( data1.get("File Info").get("Result").equals("Failure (File has 25 errors (ignored-22), 1 warnings (ignored-1), 1 infos)") ){
			 flag1 = 1;
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 2 type of Results will be shown Tasks Page , Report Preview page. For all Pass" ,1,"EQ",flag1, 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0258.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		AddRemove.clear();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Auto QC Result");
		AddRemove.put("Remove", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
	}
}
