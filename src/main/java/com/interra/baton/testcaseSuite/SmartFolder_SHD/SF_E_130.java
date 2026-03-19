package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_130 {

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
		attributeMap.put("SCENARIO",
				"Check if CPL file is scheduled manually and post QC operation is defined, all related files are moved to destination.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_130");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public SF_E_130(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_130.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream = new Vector();
		SharedStream.addElement("xml");
		try{
				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension",SharedStream );
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/";
		String moveLocation = Path + "quar_1";
		/** Copy file in smart folder. **/
		
		String streampath = SuiteUtility.accessSuiteUtility().get88Location() + "\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\"
				+ "IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV";

		SuiteUtility.accessSuiteUtility().directorycontentcopy(streampath, Path + "watch_1");
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", Path + "watch_1/CPL_IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV.xml");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");

		String Action = "";

		HashMap<String, String> Actionmap = new HashMap<String, String>();
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QAction", "Move file to");
		Actionmap.put("QFileLocation", moveLocation);

		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();

		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);

		ArrayList<String> list = new ArrayList<String>();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if (list.size() == 1 && list.contains("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct file has been scheduled...............",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct file has been scheduled.....   " + list + ".................", 1,
					"EQ", 0, 1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(Path+ "watch_1"), "(.*)", "pattern");
			List<String> listAfterMove = new ArrayList<String>();
			listAfterMove = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			if (originlist.size() == 0 && listAfterMove.size() == 8) {
				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : MOVE Operation is working fine....." + " .. ", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_130.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/";
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Path + "quar_1");
	}
}