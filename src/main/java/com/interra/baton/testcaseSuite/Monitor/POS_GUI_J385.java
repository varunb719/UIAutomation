package com.interra.baton.testcaseSuite.Monitor;
import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J385 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify user can re-position More Options column in current Columns foro Tasks in review screen.");
		attributeMap.put("JIRA_ID", "BTN");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J385");
		attributeMap.put("SVN_REVISION", "92649");
	}

	public POS_GUI_J385(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		/**Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J385, .", 1);
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		int flag = 0;
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("VR_F_0345");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase]: Testcase not present initially. ", 1);
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_F_0345");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("Pending Tasks for Review");
		MonitorTask.accessMonitorTask().moveFieldUpInOrder("More Options",6);
		
		path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "JSON Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "BVR Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "Excel Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "XML Report");
		Browser.getBrowserInstance().delay(5);
		File f = new File(path + File.separator + "10 minutes_mxf"+".json");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in json", 1, "EQ", 1, flag);
		flag=0;
		
		f = new File(path + File.separator + "10 minutes_mxf"+".xml");
		if(f.exists())
			flag++;
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in xml", 1, "EQ", 1, flag);
		flag=0;

		f = new File(path + File.separator + "10 minutes_mxf"+".bvr");
		if(f.exists())
			flag++;
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in bvr", 1, "EQ", 1, flag);
		flag=0;
	
		f = new File(path + File.separator + "10 minutes_mxf"+".pdf");
		if(f.exists())
			flag++;
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in pdf", 1, "EQ", 1, flag);
		flag=0;
	
		f = new File(path + File.separator + "10 minutes_mxf"+".xls");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in excel", 1, "EQ", 1, flag);
		flag=0;
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		/**Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("Pending Tasks for Review");
		MonitorTask.accessMonitorTask().restoreDefaults();
	}
}