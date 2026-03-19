package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I316 {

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
		attributeMap.put("SCENARIO", "Verify post qc action works with manual scheduling. -Move operation.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I316");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I316(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I316.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		/** Copy file in watch folder.**/
		SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+"/BatonDump/TestStreams/MXF/10 minutes.mxf", Path + "watch_1");
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", Path + "watch_1/10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");  
		
		String Action = "With file" ; 
		
		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QWarning", "ON");
		Actionmap.put("QAction", "Move file to");
		Actionmap.put("QFileLocation", Path + "quar_1");
		Actionmap.put("SaveReport", "ON");
		Actionmap.put("Formats", "PDF,XML,XLS,BVR");
		Actionmap.put("Templates", "Detailed Report");
		Actionmap.put("Criteria", "Always");
		
		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();
		
		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);
		/** Wait till file get completed. **/
        MonitorTask.accessMonitorTask().waitForTaskFinished();
        /** Validate the functionality for move. **/
		int count = 0;
		int flag = 0;
		List<String> quardlist1 = new ArrayList<String>();
		while (count < 30) {
			quardlist1 =  null;
			quardlist1 = SuiteUtility.accessSuiteUtility().searchFiles(new File(Path + "quar_1"),"(.*)", "pattern");
			
			System.out.println("The value of the quardlist1 list is   " + quardlist1
					+ "The size of the original list is   " + quardlist1.size());
			
			if (quardlist1.size() == 5 && quardlist1.contains("10 minutes_mxf.bvr")
					&& quardlist1.contains("10 minutes.mxf") && quardlist1.contains("10 minutes_mxf.pdf")
					&& quardlist1.contains("10 minutes_mxf.xls") && quardlist1.contains("10 minutes_mxf.xml")){
				this.objBrowser.objTLM.addReport(
						" [ Testcase | executeTestcase ] : working fine for move operation.", 1, "EQ",1, 1);
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Quar 1 list : " + quardlist1, 1);
		this.objBrowser.objTLM.addReport(" [ Testcase::executeTestcase] : working fine for move operation.",1,"EQ", flag, 1);

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I316.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Path + "quar_1");
	}
}