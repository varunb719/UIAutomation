package com.interra.baton.testcaseSuite.Bookmark;

import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AC005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the user is able to bookmark  a SAN content location..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC005");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_AC005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AC005.", 1);
		String TestDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AC005";
		File TestDir = new File(TestDirpath);
		// if the directory does not exist, create it
		try {
			if (!TestDir.exists()) {
				TestDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test_AC005 Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1);
		}
		/**
		 * Register the above created directory as Content Location
		 */
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", TestDirpath);
		if (ContentLoc.accessContentLoc().isContentLocationExists(TestDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/**
		 * Book mark the above content location
		 */
		Folders.accessFolders().addBookMark(TestDirpath);

		/**
		 * Verify the Toaster Message
		 */
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Toaster Message contains Folder added to Bookmark list.", 1,
				"EQ", SuiteUtility.accessSuiteUtility().getToasterMessage().contains("Folder added to Bookmark list") ? 1 : 0, 1);
		Browser.getBrowserInstance().delay(5);
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Folder is book marked.", 1, "EQ",
				internalList.contains("Test_AC005") ? 1 : 0, 1);
		/**
		 * Code to Delete the TestSAN Dir from SAN Location.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(TestDirpath);
		if (TestDir.exists()) {
			TestDir.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC005 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		// Delete Content Location
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AC005" };
		if (ContentLoc.accessContentLoc().isContentLocationExists(SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AC005", 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location still exists", 1);
			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
			TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Content Location Removed. Successfully : ", 1);
		}
		try {
			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllBookmarks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Bookmarks not removed. Error : " + e.toString(),
					1);
		}
	}
}