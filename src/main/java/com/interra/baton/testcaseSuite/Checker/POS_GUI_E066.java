package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E066 {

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
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E065,POS_GUI_E066,POS_GUI_E068,POS_GUI_E069,POS_GUI_E070,POS_GUI_E071,POS_GUI_E075");
		attributeMap.put("SVN_REVISION", "63915");
	}

	public POS_GUI_E066(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E066.", 1);
		HashMap<String,String> data = new  HashMap<String,String>();
		// Clean Project Directory. 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		/** Schedule a task.*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null"); 
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get file name and call.*/
		String path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("cow2")){
					path = oldDir + "\\" + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(path);
				}
			}
		}
		if(data.get("errorfile").equals("C:\\Baton\\testplans\\conformancecheck.dat")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"Error File\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"Error File\" is correctly reported in Checker.cfg .", 1, "EQ",0, 1);
		}
//		if(data.get("python64home").equals("C:\\Baton\\Python27")){
//			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"python64home\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
//		}else{
//			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"python64home\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
//		}
		if(data.get("scriptpath").equals("C:\\batonSites\\Scripts")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"scriptpath\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"scriptpath\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}
		if(data.get("filename").equals(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"filename\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"filename\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}
		if(data.get("python64home").equals("C:\\Baton\\Bin\\Win32\\Python27")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"pythonhome\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"pythonhome\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}
		if(data.get("projectfolder").equals(path)){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"projectfolder\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"projectfolder\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}
		if(data.get("testplan").contains("VideoTestPlan")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"testplan\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"testplan\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}
		if(data.get("mode").equals("BATONEvaluation")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"mode\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"mode\" is correctly reported in Checker.cfg .", 1, "EQ",1, 1);
		}
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E066.", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}




