package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_039 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to provide a single scan time and save the settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_039");
		attributeMap.put("SVN_REVISION", "71438");

	}

	public SF_E_039(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_039 ..... ",

				1);

		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		TreeMap<String, String> inneMap1 = new TreeMap<String, String>();
		TreeMap<String, String> inneMap2 = new TreeMap<String, String>();
		TreeMap<Integer, TreeMap<String, String>> out = new TreeMap<Integer, TreeMap<String, String>>();
		TreeMap<String, String> set = new TreeMap<String, String>();
		TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> outermap1 = new TreeMap<String, TreeMap<Integer, TreeMap<String, String>>>();
		inneMap1.put("Day", "Mon");
		inneMap1.put("From", "17:00");
		inneMap1.put("To", "18:00");
		out.put(1, inneMap1);
		outermap1.put("Scan smart folder between", out);
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("Teh value of the Toaster message is  " + s);
		if (s.trim().equals("Smartfolder updated successfully")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS :The setting should not be saved and error should be reported as Time overlapping not allowed...."
							+ " .. ",
					1, "EQ", 1, 1);
			return;
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :The setting should not be saved and error should be reported as Time overlapping not allowed..."
						+ " .. ",
				1, "EQ", 0, 1);
		return;

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_041 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);

	}

}
