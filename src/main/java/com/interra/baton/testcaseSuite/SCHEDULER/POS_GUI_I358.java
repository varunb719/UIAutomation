package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
public class POS_GUI_I358 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check by specifying cores while scheduling so that the specified cores is more than the cores per task specified globally");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I358");
		attributeMap.put("SVN_REVISION", "92414");
		attributeMap.put("Edition", "NotSL8");
	}
	public POS_GUI_I358(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I358", 1);
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "4"); 
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Browser.getBrowserInstance().delay(60);
		Folders.accessFolders().scheduleTaskWithCore(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+ "MXFStreams"+File.separator+"Animax"+File.separator+"TEST-ANIMAX.MXF", "AllFormatTestPlan", "High","4");
		/** Wait for completion of file. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("TEST-ANIMAX.MXF");
		TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("TEST-ANIMAX.MXF");
		String result1 = data2.get("Allocated Cores");
		TLM.accessTLM().addReport("Used Core " +result1, 1);
		if(result1.contains("4")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Allocated Core is same as given while Selecting Test Plan that is 4",1,"EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Allocated Core is same as given while Selecting Test Plan that is 4",1,"EQ",0,1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_I358", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "4"); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	}
}