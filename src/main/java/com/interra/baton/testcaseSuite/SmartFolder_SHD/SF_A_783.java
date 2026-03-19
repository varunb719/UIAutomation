package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_783 {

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
		attributeMap.put("SCENARIO",
				"<Verify that  remaining actions happens , if Move operation fails. -with Execute Script>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_783");
		attributeMap.put("SVN_REVISION", "74152");
	}

	public SF_A_783(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_783 ..... ",

				1);

		String location = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		JSONObject obj = new JSONObject();
		obj.put("locName", "SF_A_783_SharedLocation");
		obj.put("login", "media".toString());
		obj.put("password", "CMmzG^t6HUhw".toString());
		obj.put("location", "\\\\" + location + "\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump".toString());
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
		} catch (Exception e) {
			e.printStackTrace();
		}

		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String movelocation = "\\\\" + location + "\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_2";
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		String executablePath = null;
		String scriptPath = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
			executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
			scriptPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\batonDump\\Script\\Script.py";
		} else {
			executablePath = "/Applications/Baton/python/Python";
			scriptPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/batonDump/Script/Script.py";
		}

		// Alerts Details

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "MOVEPOSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { movelocation });

		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		/**
		 * After adDding Post QC Edit The Filter
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("Execute Script", new String[] { "Asynchronous", executablePath, scriptPath });
		outermap.put("Perform these actions", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "MOVEPOSTQC");

		TreeMap<String, String> set = new TreeMap<String, String>();
		TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> outermap2 = new TreeMap<String, TreeMap<Integer, TreeMap<String, String>>>();
		set.put("Perform remaining actions, if any action fails", "ON");
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap2);
		/**
		 * Now Click on Resume watching
		 */
		// Now delete the Content location
		String[] content = { "\\\\" + location + "\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump" };
		ContentLoc.accessContentLoc().deleteConLocation(content, 1);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.contains("Shakira.mp4")) {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Files are not getting Schedule..................", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Files are not getting Schedule..................", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(50);
		int count = 0;
		int flag = 0;
		String path1 = SuiteUtility.accessSuiteUtility().getLocalResourcePath() + "/batonDump/WatchDump/quar_2";
		while (count < 30) {

			List<String> scriptpath = new ArrayList<String>();
			scriptpath = this.searchFiles(new File(path1), "(.*)", "pattern");
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(movelocation), "(.*)", "pattern");
			List<String> originlist2 = new ArrayList<String>();
			originlist2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			if (scriptpath.size() == 1 && scriptpath.contains("10 minutes.mxf") && originlist.size() == 0
					&& originlist2.size() == 1) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS :Excution of the Script is running fine.............."
								+ " .. ",
						1, "EQ", 1, 1);
				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Excution of the Script is running fine......................"
						+ " .. ",
				1, "EQ", flag, 1);

	}

	public List<String> searchFiles(File directory, String searchString, String searchType) {
		String s1 = directory.toString();
		System.out.println("The value of the String is  " + s1);
		List<String> listFiles = new ArrayList<String>();
		for (File fileName : directory.listFiles()) {
			if (fileName.isDirectory()) {
				listFiles.addAll(searchFiles(fileName, searchString, searchType));
			} else {
				if (searchType.equals("name")) {
					if (fileName.getName().equals(searchString)) {
						listFiles.add(fileName.getAbsolutePath());
					}
				} else if (searchType.equals("pattern")) {
					Pattern p = Pattern.compile(searchString);
					Matcher m = p.matcher(fileName.getName());
					if (m.matches()) {
						String s = fileName.getAbsolutePath();
						String[] array = null;
						if (s.contains("\\")) {
							array = s.split("\\\\");
						}
						if (s.contains("/")) {
							array = s.split("/");
						}
						if (array.length != 0) {
							int length = array.length;
							listFiles.add(array[length - 1]);

						}
					}
				}
			}
		}
		String del = null;
		for (String s : listFiles) {
			if (s.contains("Thumbs.db")) {
				del = s;
				break;
			}
		}
		listFiles.remove(del);

		return listFiles;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_783 ..... ", 1);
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
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}

}
