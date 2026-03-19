package com.interra.baton.testcaseSuite.Checker;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E044 {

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
		attributeMap.put("SCENARIO", "<Verify that Baton use that much core as defined in the Configure Muti-core Setting "
		+"dialog even though the license file has more core then the machine capacity.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E044");
		attributeMap.put("SVN_REVISION", "63915");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E044(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E044.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", Localchecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		
		/** Goto Checker Server */	 
		if(Checkers.accessCheckers().isCheckersServerExists(Localchecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
		
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);

		// Clean Project Directory. 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		
		/** Schedule a task.*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null"); 
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** */
		int flag = 0;
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("cow2")){
				BufferedReader br = null;
				try {
					String sCurrentLine;
					br = new BufferedReader(new FileReader(oldDir +"\\" +name + "\\checker.cfg" ));
					while ((sCurrentLine = br.readLine()) != null) {
						if(sCurrentLine.toString().equals("cpus = 1")){
							flag = 1;
							break;
						}
					}

				} catch (IOException e) {
					e.printStackTrace();
				}
				}
			}
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : File use onle 1 core of checker.", 1, "EQ",flag, 1);
		
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E044.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}



