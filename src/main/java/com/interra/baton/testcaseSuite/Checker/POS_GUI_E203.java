package com.interra.baton.testcaseSuite.Checker;
import java.io.File;
import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E203 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify content size is dumped correctly in case of partial analaysis");
		attributeMap.put("JIRA_ID", "BTN-35382");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E203");
		attributeMap.put("SVN_REVISION", "95678");
	}

	public POS_GUI_E203 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E203.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_E203");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String TestPlan = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump/TestPlan/POS_GUI_E203.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(TestPlan);
		}catch(Exception e){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(5);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap <String,String> Data = new HashMap<String, String>();
		Data.put("Copy shared files for verification", "ON");
		Checkers.accessCheckers().basicSettiingAction(Localchecker, Data, "Save");
		HashMap<String,String> data = new  HashMap<String,String>();
		/***   Clean Project Directory.  ***/ 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		
		/*** Schedule a task. ***/
		Object TaskReport = null;
		XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<String> verifyFileParams = new Vector<String>();
		verifyFileParams.addElement("POS_GUI_E203");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3");
		/*******************************************************************/
		try {
			TaskReport = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,1);
			return;
		}
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get file name and call.*/
		String path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("in-process")){
					System.out.println("in-process folder");
				}else{
					path = oldDir + "\\" + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(path);
					System.out.println(data);
				}
			}
		}
//		if(data.get("contentsize").equals("9279749"))
			TLM.accessTLM().addReport(" REPORT | TestCases ] : ContentSize reported correctly",1, "EQ",data.get("contentsize").equals("9279749")?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E203.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_E203");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap <String,String> Data = new HashMap<String, String>();
		Data.put("Copy shared files for verification", "OFF");
		Checkers.accessCheckers().basicSettiingAction(Localchecker, Data, "Save");
	}
}