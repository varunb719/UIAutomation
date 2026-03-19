package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.google.common.io.Files;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y097 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String taskID;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user is able to search the scheduled tasks from GUI on the basis of multiple local content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y097");
		attributeMap.put("SVN_REVISION", "91570");
	}

	public POS_GUI_Y097(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y097. ", 1);
		/**
		 * Register Content Location.
		 */
		Navigator.navigateTo("SETUP");
		/**
		 * Register the above created directory as Content Location
		 */
		String LocalDirpath = SuiteUtility.accessSuiteUtility().getLocalDumpPath();
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "TestLocationY097");
		map.put("Location *", LocalDirpath);
		if (ContentLoc.accessContentLoc().isContentLocationExists(LocalDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/**
		 * Scheduling the file from the required registered location.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3" + File.separator
				+ "Main Hoon Don.mp3";
		String originalLocalPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "WatchDump"
				+ File.separator + "play_1" + File.separator + "Main Hoon Don.mp3";
		/**
		 * Copy file from source to destination (in local location so as to
		 * rename later).
		 */
		File srcFile = new File(Path);
		File destFile = new File(originalLocalPath);
		try {
			Files.copy(srcFile, destFile);
			if (destFile.exists()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is copied successfully. ", 1);
			} else {
				TLM.accessTLM().addReport("[MESS | executeTestcase] : File is not copied successfully. ", 1);
				return;
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport(
					"[MESS | executeTestcase] : File is not copied successfully. Exception occurred while performing copy operation.",
					1);
			return;
		}
		/**
		 * Schedule a File with the above registered Local content location.
		 **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(originalLocalPath);
		try {
			taskID = (String) AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Now search for this File **/
		map.clear();
		ArrayList<String> list = new ArrayList<String>();
		map.clear();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add(LocalDirpath + " on " + SuiteUtility.accessSuiteUtility().getSystemName());
		map1.put("Content Location", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : " + internalList, 1);
		if (internalList.size() == 2 && internalList.contains("Main Hoon Don.mp3")) {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : User is able to search the scheduled tasks from GUI on the basis of multiple local content location",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : User is able to search the scheduled tasks from GUI on the basis of multiple local content location",
					1, "EQ", 0, 1);
		}

		/** Delete All the scheduled tasks. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector();
		QueueTaskID.addElement(taskID.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
			AdminBaton.execute("Tasks.deleteCompletedTasks", Queuevector);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete the File imported **/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(originalLocalPath);
	}

	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0)
				break;
		}
		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
				list1.add(ele.getText());
			}
		}
		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y097. ", 1);
		/**Delete registered Local Content Location**/
		String LocalDirpath = SuiteUtility.accessSuiteUtility().getLocalDumpPath();
		String[] contentLocArr = { LocalDirpath + " on " + SuiteUtility.accessSuiteUtility().getSystemName()};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Content Location Removed. Successfully : ", 1);
		Browser.getBrowserInstance().delay(10);
	}
}
