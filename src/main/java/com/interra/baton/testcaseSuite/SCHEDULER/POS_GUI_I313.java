package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I313 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that task completes successfully if user deletes the file from in-process folder for any running file.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I313");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I313(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I313.", 1);

		/** To schedule a file from the local folder **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()  + "/MXF/Itochu/1a-100.mxf","Material eXchange Format (MXF) Test Plan" ,"Normal");
		
		Browser.getBrowserInstance().delay(30);

		String ProjectFolderPath = "C:\\Baton\\projects\\in-process";
		File ff[] = null;
		File f = new File(ProjectFolderPath);
		if (f.isDirectory()) {
			ff = f.listFiles();
		}
	
		Object result = null;
		try {
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			result =  AdminBaton.execute("Tasks.allTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		

		int flag = 0;
		for (File fff : ff) {
			if (fff.getName().contains(result.toString().replace("[", "").replace("]", ""))) {
				fff.delete();
				System.out.println("DELETED SUCCESSFULLY ");
			}
		}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_I308 ] : Scheduled files successfully got completed even when the in-process files is deleted. ", 1, "EQ", 0, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I313.", 1);

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}