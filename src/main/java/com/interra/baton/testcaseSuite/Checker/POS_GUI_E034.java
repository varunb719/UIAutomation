package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E034 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that no movement of task projects would be done from one project folder to another one.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E034");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public POS_GUI_E034(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E034.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", Localchecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		/** Create new directory */	
		String newDir = "d:\\temp";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/** Create new directory */	
		String newsecondDir = "d:\\temp2";
		File newsecondFile = new File(newsecondDir);
		if(newsecondFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/** Goto Checker Server */	 
		if(Checkers.accessCheckers().isCheckersServerExists(Localchecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Checker Server is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
		// Add new Project
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		// Schedule a file
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag = 0;
		File file1 = new File(newDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("cow2")){
					flag = 1;
					break;
					}
				}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current default project folder wroking properly.", 1, "EQ",flag, 1);
		// Add new Project
		Checkers.accessCheckers().projectFolderAction(Localchecker, newsecondDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newsecondDir, "Set As Current", "Add");
		// Schedule a file
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag2 = 0;
		File file2 = new File(newsecondDir);
		if(file2.isDirectory()){
			for(String name : file2.list()){
				if(name.contains("cow2")){
					flag2 = 1;
					break;
					}
				}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current default project folder wroking properly.", 1, "EQ",flag2, 1);
		}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E034.", 1);
		String newDir = "d:\\temp";
		String newsecondDir = "d:\\temp2";
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newsecondDir, "Delete", "Ok");
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}



