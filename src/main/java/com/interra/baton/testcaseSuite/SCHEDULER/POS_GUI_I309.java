package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I309 {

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
		attributeMap.put("SCENARIO", "Verify that the file created in 'in-process' folder of checker server projects is deleted when a task is aborted by User.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I309");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I309(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I309.", 1);

		/** To schedule a file from the local folder **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/Mpeg2TPTStreams/Turner/Nielsen/TBS_20111201-1200_Home Improvement.mpg",
				"Global Test Plan With all check enable", "Normal");
		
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
		
		System.out.println("RESULT  " + result.toString());

		int flag = 0;
		for (File fff : ff) {
			System.out.println("FFF" + fff.getName());
			if (fff.getName().contains(result.toString().replace("[", "").replace("]", ""))) {
				flag = 1;
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_I307 ] : Scheduled files successfully found inside the in-process folder ", 1, "EQ", flag, 1);
		
		//To abort the file.
		ArrayList<String> task = new ArrayList<String>();
		task.add("TBS_20111201-1200_Home Improvement.mpg");
		MonitorTask.accessMonitorTask().abortTaskInProgress(task);     
		
		ProjectFolderPath = "C:\\Baton\\projects\\in-process";
		File ff1[] = null;
		File f1 = new File(ProjectFolderPath);
		if (f1.isDirectory()) {
			ff1 = f1.listFiles();
		}
		
		int flag1 = 0;
		for(File fff : ff1){
			if(fff.getName().contains(result.toString())){
				flag1 = 1;
			}
		}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_I308 ] : Scheduled files successfully not found inside the in-process folder when we abort the task ", 1, "EQ", flag1, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I309.", 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}