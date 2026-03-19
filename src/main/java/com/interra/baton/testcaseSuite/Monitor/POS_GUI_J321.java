package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J321 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can schedule the given stream from FTP content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J321");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J321(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J321.", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/play_1/manifest_bug.mpd";
		/**
		 * Check for the number of files present in folder initially.
		 */
		String destPath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+ "WatchDump"+File.separator+"play_1";
		File folder = new File(destPath);
		/**
		 * Delete all the files initially.
		 */
		File[] listOfFiles = folder.listFiles();
		if(listOfFiles.length > 0) {
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(destPath);
		}
		/**
		 * Copy File from FTP Location to WatchDump folder (play_1)
		 */
		String srcPath = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()+ File.separator +"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"Interra-DMG"+File.separator+"BTN-28721";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(srcPath, destPath);
		/**
		 * Schedule one file.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for the tasks to get complete.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Refresh the browser.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Click on File name.
		 */
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		for (WebElement elem :ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && elem.getText().equals("manifest_bug.mpd")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on File Name on All Tasks Page.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Navigate to VR window.
		 */
		Browser.getBrowserInstance().delay(3);
		for (String windowHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(windowHandle);
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Check for H264 under Video node.
		 */
		int flag =0;
		outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("trackVideoSuccess")) {
				List<WebElement> sibling = ElementParser.accessParser().getListOfFollowingSiblingElements(elem);
				for(WebElement ele : sibling) {
					if(ele.getText().contains("H264 Video")) {
						flag =1;
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: H264 found under Video node. ", 1, "EQ", flag, 1);
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		/**
		 * Delete all the files.
		 */
		listOfFiles = folder.listFiles();
		if(listOfFiles.length > 0) {
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(destPath);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J321", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}