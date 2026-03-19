package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E031 {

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
		attributeMap.put("SCENARIO", "<Verify that user should be able to remove the user defined project folder from Baton.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E031,POS_GUI_E032");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public POS_GUI_E031(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E031.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		// Create new directory
		String newDir = "d:\\temp";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		// Add new Project
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");

		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+"AAC"+File.separator+"GeneratedStreams"+File.separator+"AACSSR22050"+File.separator+"cow2.aac";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Direrctory is not delete.", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Direrctory is not delete.", 1, "EQ",0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E031. ", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}


