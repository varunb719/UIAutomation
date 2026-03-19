package com.interra.baton.testcaseSuite.Bookmark;

import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AC014 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that when bookmark is associated with  a local content location and the content location is deleted physically from the system.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC014");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_AC014(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AC014.", 1);
		String outerDirpath = "D:" + File.separator + "Test_OuterDir";
		String innerDirPath = outerDirpath + File.separator + "Test_InnerDir";
		File outerDir = new File(outerDirpath);
		File innerDir = new File(innerDirPath);
		// if the directory does not exist, create it
		try {
			if (!outerDir.exists()) {
				outerDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test Outer Folder is now created.", 1);
				if (!innerDir.exists()) {
					innerDir.mkdir();
					TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test Inner Folder is now created.", 1);
				}
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folders already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folders not created.", 1);
		}
		/**
		 * Register the above created directory as Content Location
		 */
		map = new TreeMap<String, String>();
		map.put("Name *", "TestLocation");
		map.put("Location *", outerDirpath);
		if (ContentLoc.accessContentLoc().isContentLocationExists(outerDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/**
		 * Book mark the above content location
		 */
		Folders.accessFolders().addBookMark(innerDirPath);
		Browser.getBrowserInstance().delay(5);
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Folder is book marked.", 1, "EQ",
				internalList.contains("Test_InnerDir") ? 1 : 0, 1);
		/**
		 * Code to Delete the inner Dir which is bookmarked.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(innerDirPath);
		if (innerDir.exists()) {
			innerDir.delete();
		}
		/**
		 * Navigated back to Explorer and navigate to Outer Dir Content Location
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getAttribute("href").contains("#Folders/Explorer/Browse")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Navigated to Explorer.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(outerDirpath);
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		/**
		 * Click on Refresh Button
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj())) {
			if (elem.getText().contains("Refresh")) {
				TLM.accessTLM().addReport(
						" [ Testcase | executeTestcase ] : Refresh Button is clicked after selecting Content Location.",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Navigate Back to Bookmarks and click on the Path of above created
		 * book mark
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getAttribute("href").contains("#Folders/Bookmarks")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Navigated to Bookmarks.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("normalLink") && elem.getText().contains(innerDirPath)) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Path selected from the bookmarked folder.",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Verify the Toaster Message
		 */
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Path does not exist");
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Toaster Message contains PATH DOES NOT EXIST.", 1,"EQ", flag, 1);
		/**
		 * Delete the outer directory created.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(outerDirpath);
		if (outerDir.exists()) {
			outerDir.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC014 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		// Delete Content Location
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		String outerDirpath = "D:" + File.separator + "Test_OuterDir";
		String[] contentLocArr = { outerDirpath + " on " + hostname };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Content Location Removed. Successfully : ", 1);
		try {
			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllBookmarks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Bookmarks not removed. Error : " + e.toString(),
					1);
		}
	}
}