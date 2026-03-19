package com.interra.baton.testcaseSuite.Bookmark;

import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AC043 {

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
				"Verify that Baton should not crashes on clicking Bookmark tab and after bookmarking a folder having unicode character with it.");
		attributeMap.put("JIRA_ID", "BTN-1423");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC043");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_AC043(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AC043.", 1);
//		String srcpath = SuiteUtility.accessSuiteUtility().getLocalDumpPath();

		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String unicodeFolderPath = srcpath + File.separator+"BatonDump" + File.separator + "WatchDump" + File.separator + "Test_watch_뮻호뮻호1";
		File unicodeDir = new File(unicodeFolderPath);
		// if the directory does not exist, create it
		try {
			if (!unicodeDir.exists()) {
				unicodeDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test Unicode Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder not created.", 1);
		}
		/**
		 * Register the above created directory as Content Location 
		 */
		map = new TreeMap<String, String>();
		map.put("Name *", "TestLocation");
		map.put("Location *", unicodeFolderPath);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		if (ContentLoc.accessContentLoc().isContentLocationExists(unicodeFolderPath, 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/**
		 * Book mark the above content location
		 */
		Folders.accessFolders().addBookMark(unicodeFolderPath);
		Browser.getBrowserInstance().delay(5);
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Folder is book marked.", 1, "EQ",
				internalList.contains("Test_watch_뮻호뮻호1") ? 1 : 0, 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("normalLink") && elem.getText().contains(unicodeFolderPath)) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Path selected from the bookmarked folder.",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verification of "No Files Found" text and "Refresh Button" clickable
		 */
		int flag =0;
		if(FolderOR.getElement("NO_FILES_FOUND").isDisplayed())
		{
			flag =1;
		}
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : No Files Found is shown after selecting Path of Bookmarked Folder.", 1, "EQ", flag, 1);
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj())) {
			if (elem.getText().contains("Refresh")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Refresh Button is clickable after selecting Path of Bookmarked Folder.",
						1, "EQ", SuiteUtility.accessSuiteUtility().checkElementIsClickable(elem), 1);
				break;
			}
		}
		/**
		 * Delete the directory created.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(unicodeFolderPath);
		if (unicodeDir.exists()) {
			unicodeDir.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC043 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		//Delete Content Location
		String hostname = "unknown";
		try
		{
		    InetAddress addr;
		    addr = InetAddress.getLocalHost();
		    hostname = addr.getHostName();
		}
		catch (Exception error)
		{
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Hostname cannot be resolved.", 1);
		}
		String unicodeFolderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "WatchDump" + File.separator + "Test_watch_뮻호뮻호1" +  " on " +hostname;
		String[] contentLocArr = {unicodeFolderPath};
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