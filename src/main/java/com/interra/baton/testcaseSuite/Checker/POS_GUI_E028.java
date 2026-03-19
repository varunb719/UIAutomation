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

public class POS_GUI_E028 {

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
		attributeMap.put("SCENARIO", "<Verify that user is able to set a user defined project as current project folder if the existing 'current project' folder is a user defined folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E028");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public POS_GUI_E028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E028.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		// Create new directory
		String newDir = "d:\\temp";
		String secondNewDir = "d:\\temp2";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		File newFile2 = new File(secondNewDir);
		if(newFile2.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile2.mkdir();
		}
		// Add new Project
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, secondNewDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, secondNewDir, "Set As Current", "Add");
		// Schedule a file
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");
		// 
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag = 0;
		File file1 = new File(secondNewDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("cow2")){
					flag = 1;
					break;
					}
				}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current default project folder wroking properly.", 1, "EQ",flag, 1);
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E028.", 1);
		String newDir = "d:\\temp";
		String secondNewDir = "d:\\temp2";
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
		Checkers.accessCheckers().projectFolderAction(Localchecker, secondNewDir, "Delete", "Ok");
		// /**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}

