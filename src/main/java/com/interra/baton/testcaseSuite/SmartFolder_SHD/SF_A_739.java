package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_739 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Check that status page is displayed in the smart folder.Note: Check for all the content location......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_739");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public SF_A_739(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_739 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Large Stream Copy
		 */

		String filelarge = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filelarge + "/MP4/DeluxeDigital/a1-9605_s1-178234_Output.MP4", path);

		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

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

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { copyLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.contains("Thumbs.db")) {
			list.remove("Thumbs.db");
		}
		try {
			list.remove(".DS_Store");
		} catch (Exception e) {

		}
		if (list.size() == 1 && list.get(0).equals("a1-9605_s1-178234_Output.MP4")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed..................",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct Files are Processed   " + list + ".................", 1, "EQ", 0,
					1);
		}
		// Go to Status Page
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
		Navigator.navigateTo("Smart Folders");
//		SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		Browser.getBrowserInstance().delay(5);
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		Browser.getBrowserInstance().delay(5);
		outerloop: for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != element.getAttribute("class") && element.getAttribute("class").equals("statusicon")
					&& null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("statusBtn")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on  Status Page  of " + " Smart folder  .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break outerloop;
			}
		}

		Browser.getBrowserInstance().delay(5);
		

		int flag = 0;
		int flag1 = 0;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//		WebElement elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='statuswindow']"));
			System.out.println("The value of the text is  " + elem1.getText());
			if (elem1.getText().contains("a1-9605_s1-178234_Output.MP4")) {
				flag = 1;
			}
			if (elem1.getText().contains("Running")) {
				flag1 = 1;
			}
		}
		Browser.getBrowserInstance().delay(3);

		/**
		 * Click on the Pending Jobs Button
		 */

		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			WebUtility.accessWebUtility().clickElement(elem);
			if (elem.getText().equals("Clean Pending/Running Jobs")) {
				TLM.accessTLM().addReport(
						" [ REPORT | editSetting ] : Clicking done on  Clean Pending/Running Jobs  "
								+ " Smart folder  .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				try {
					if(elem.isDisplayed()) {
						elem.click();
					//TLM.accessTLM().addReport("fsdfsdfsdf", WebUtility.accessWebUtility().clickElement(elem) );
					}
					
				}
				catch(Exception e) {
					
				}
				break;
			}
		}

		/**
		 * After that validating that no task and actiuon is shown
		 */

		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		int flag2 = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().equalsIgnoreCase("No running/pending jobs.")) {
				flag2 = 1;
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		System.out.println("Teh valyue of the flag is   " + flag);
		System.out.println("Teh valyue of the flag is   " + flag1);
		System.out.println("Teh valyue of the flag is   " + flag2);
		if (flag == 1 && flag1 == 1 && flag2 == 1) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS :the pending jobs such as :�Copy/Move/Copy report� is cancelled� and a  message is displayed as �All pending/Running Jobs cleared�....................."
							+ " .. ",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS :the pending jobs such as :�Copy/Move/Copy report� is cancelled� and a  message is displayed as �All pending/Running Jobs cleared�....................."
							+ " .. ",
					1, "EQ", 0, 1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(120);
		int count = 0;
		while (count < 50) {

			List<String> originlist = new ArrayList<String>();
			List<String> movelist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			System.out.println("The value of the original list is   " + originlist
					+ "The size of the original list is   " + originlist.size());
			movelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation), "(.*)", "pattern");
			if (originlist.size() == 1 && movelist.size() == 0 && originlist.contains("a1-9605_s1-178234_Output.MP4")) {
				System.out.println("The value of the list is   " + movelist.size());
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for �All pending/Running Jobs cleared� .............."
								+ " .. ",
						1, "EQ", 1, 1);
				return;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for �All pending/Running Jobs cleared�......................"
						+ " .. ",
				1, "EQ", 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_739 ..... ", 1);
		/** Delete Task. */

		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	}
}
