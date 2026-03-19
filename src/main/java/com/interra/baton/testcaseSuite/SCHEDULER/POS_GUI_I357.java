package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import javax.mail.Folder;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class POS_GUI_I357 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check by specifying cores while scheduling so that the specified cores is less than the cores per task specified globally");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I357");
		attributeMap.put("SVN_REVISION", "92421");
		attributeMap.put("Edition", "NotSL8");
	}
	public POS_GUI_I357(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I357", 1);
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "8"); 
		checkerCore1.put("Cores per Task", "5");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Browser.getBrowserInstance().delay(60);
		Folders.accessFolders().scheduleTaskWithCore(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax/TEST-ANIMAX.MXF", "AllFormatTestPlan", "High","3");
		/** Wait for completion of file. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("TEST-ANIMAX.MXF");
		TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("TEST-ANIMAX.MXF");
		String result1 = data2.get("Allocated Cores");
		TLM.accessTLM().addReport("Used Core " +result1, 1);
		if(result1.contains("3")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Allocated Core is same as given while Selecting Test Plan that is 3",1,"EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Allocated Core is same as given while Selecting Test Plan that is 3",1,"EQ",0,1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_I357", 1);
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