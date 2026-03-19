package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_741 {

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
		attributeMap.put("SCENARIO", "<Check that once the Q/P is finished , the file removed from the status page>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_741");
		attributeMap.put("SVN_REVISION", "71780");
	}

	public SF_A_741(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_741 ..... ",

		1);
		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(
				filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/v6.0/HEVC_MP4/BTN-11475/Generated_HEVC.mp4",
				path);
		/**
		 * Change the Smart folder to Advance mode
		 */
//		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Video Format", "is in", "HEVC Video" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		/**
		 * Now Add Post QC
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PostQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Video Format", "is in", "HEVC Video" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		Browser.getBrowserInstance().delay(30);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("Generated_HEVC.mp4")) {
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......",
					1, "EQ", 0, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> originlist2 = new ArrayList<String>();
			originlist2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			if (originlist.size() == 1 && originlist2.size() == 0 && originlist.contains("Generated_HEVC.mp4")) {

				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : move operation is working fine....." + " .. ", 1, "EQ", flag, 1);

		// Now go to Status Page And Validate that Generated_HEVC.mp4

		if (path.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				path = path.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + path);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");

		SmartFolder.accessSmartFolder().openSmartFolder(path);

		Browser.getBrowserInstance().delay(5);

		for (WebElement element : ElementParser.accessParser().getListOfElements("nav",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
			actions.moveToElement(element).build().perform();
			break;
		}

		for (WebElement element : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (element.getText().trim().equals("Status")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on  status Page  of " + " Smart folder  .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(1);

		Browser.getBrowserInstance().delay(3);
		int flag2 = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			System.out.println("The value of the time is   " + elem.getText());
			if (elem.getText().equalsIgnoreCase("No running/pending jobs.")) {
				flag2 = 1;
				break;
			}
		}

		System.out.println("Teh valyue of the flag is   " + flag2);
		if (flag2 == 1) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS :the no files are displayed and a message is displayed as : �No running/pending jobs.�....................."
							+ " .. ",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS :the no files are displayed and a message is displayed as : �No running/pending jobs.�....................."
							+ " .. ",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_741 ..... ", 1);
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