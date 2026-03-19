package com.interra.baton.testcaseSuite.SCHEDULER;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.apache.xmlrpc.XmlRpcClient;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
public class POS_GUI_I007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verification of the Local,FTP,Shared Content Locations and their Scheduling>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I007");
		attributeMap.put("SVN_REVISION","63360");
	}

	public POS_GUI_I007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I007 ..... ",1);
		SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/AAC/GeneratedStreams/AACSSR22050/3.aac",
				SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/WatchDump/watch_1");
		/** Scheduling a Task from Shared Location. */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/AAC/GeneratedStreams/AACSSR22050/cow2.aac","Video Test Plan" ,"null");
		/** Wait for task finished.*/
		List<String> tasklist= new ArrayList<String>();
		int flag=0;
		tasklist= MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if(tasklist.contains("cow2.aac")){
			flag=1;
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file is scheduled through Shared Location", 1, "EQ",flag,1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();  
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		flag=0;
		/** Scheduling a Task from FTP Location */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/watch_1","Video Test Plan" ,"null");
		/** Wait for task finished.*/
		tasklist= MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if(tasklist.contains("3.aac")){
			flag=1;
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file is scheduled through FTP Location", 1, "EQ",flag,1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();  
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I007.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
        /*** Delete The Local Content location ***/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1");
	}
}
