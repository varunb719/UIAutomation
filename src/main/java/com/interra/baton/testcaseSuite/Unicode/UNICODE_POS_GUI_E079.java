package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_E079 {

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
		attributeMap.put("SCENARIO", "<verify the Stream path is properly Dumped if the name of the stream is in unicode When Stream is Scheduled using FTP>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_E079");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_E079 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_E079.", 1);
		HashMap<String,String> data = new  HashMap<String,String>();
		// Clean Project Directory. 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		/** Schedule a task.*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation()+ "TestStreams/UniCodeMP3/¥«¹«§.mxf","Material eXchange Format (MXF) Test Plan" ,"null"); 
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get file name and call.*/
		String path = "";
		File file1 = new File(oldDir);
	outer:	if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("in-process")){
					System.out.println("in-process folder");
				}else{
					path = oldDir + "\\" + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(path);
					System.out.println(data);
					break outer;
				}
			}
		}
		if(data.get("errorfile").equals("C:\\Baton\\testplans\\conformancecheck.dat")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"Error File\" is correctly reported in Checker.cfg . :: " + data.get("errorfile"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"Error File\" is correctly reported in Checker.cfg .:: " + data.get("errorfile"), 1, "EQ",0, 1);
		}
		if(data.get("python64home").equals("C:\\Baton\\python310")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"python64home\" is correctly reported in Checker.cfg .:: " + data.get("python64home"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"python64home\" is correctly reported in Checker.cfg .:: " + data.get("python64home"), 1, "EQ",0, 1);
		}
		if(data.get("scriptpath").equals("C:\\Baton\\scripts")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"scriptpath\" is correctly reported in Checker.cfg .:: " + data.get("scriptpath"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"scriptpath\" is correctly reported in Checker.cfg .:: " + data.get("scriptpath"), 1, "EQ",0, 1);
		}
		if(data.get("filename").contains(oldDir) && data.get("filename").contains("¥«¹«§") ){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"filename\" is correctly reported in Checker.cfg .:: " + data.get("filename"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"filename\" is correctly reported in Checker.cfg .:: " + data.get("filename"), 1, "EQ",0, 1);
		}
		if(data.get("projectfolder").equals(path)){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"projectfolder\" is correctly reported in Checker.cfg .:: " + data.get("projectfolder"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"projectfolder\" is correctly reported in Checker.cfg .:: " + data.get("projectfolder"), 1, "EQ",0, 1);
		}
		if(data.get("testplan").contains("MaterialeXchangeFormat(MXF)TestPlan")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"testplan\" is correctly reported in Checker.cfg .:: " + data.get("testplan"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"testplan\" is correctly reported in Checker.cfg .:: " + data.get("testplan"), 1, "EQ",0, 1);
		}
		if(data.get("mode").equals("BATONVM")){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"mode\" is correctly reported in Checker.cfg .:: " + data.get("mode"), 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : \"mode\" is correctly reported in Checker.cfg .:: " + data.get("mode"), 1, "EQ",0, 1);
		}
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_E079.", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}




