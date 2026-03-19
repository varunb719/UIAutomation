package com.interra.baton.testcaseSuite.Bookmark;

import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AC013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that upon deletion of a SAN content location the bookmarks associated with are also deleted ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC013");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_AC013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws UnknownHostException *
	 ************************/
	public final void executeTestcase() throws UnknownHostException {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AC013.", 1);
		String TestDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AC013";
		File TestDir = new File(TestDirpath);
		// if the directory does not exist, create it
		try {
			if (!TestDir.exists()) {
				TestDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test_AC013 Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1,"EQ",0,1);
			return;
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
		Navigator.navigateTo("SETUP");
		Folders.accessFolders().addBookMark(TestDirpath);
//		Browser.getBrowserInstance().delay(2);

		/**
		 * Verify the Toaster Message
		 */
		String msgDeleteALLTemplate = null;
	    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Folder added to Bookmark list");
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Toaster Message contains Folder added to Bookmark list.", 1,"EQ", flag, 1);
		Browser.getBrowserInstance().delay(5);
		/**
		 * Verify folder is Bookmarked.
		 */
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Folder is book marked.", 1, "EQ",
				internalList.contains("Test_AC013") ? 1 : 0, 1);
		
		/**
		 * Delete the Content Location REgistered above.
		 */
		String[] contentLocArr = {TestDirpath + " on " + InetAddress.getLocalHost().getHostName()};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		/**
		 * Check if the Bookmark is Deleted.
		 */
		int flag1 = 0;
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = Folders.accessFolders().VerifyFolderIsBookMarked();
		if (internalList1.contains("Test_AC013")) {
			flag1 += 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : BookMarked folder is deleted upon deletion of SAN  content location.", 1, "EQ",
				flag1, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC013 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		// Delete Content Location
		String outerDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AC013";
		String[] contentLocArr = { outerDirpath+" on "+SuiteUtility.accessSuiteUtility().getSystemName()};
		if (ContentLoc.accessContentLoc().isContentLocationExists(outerDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Content location still exists", 1);
			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
			TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Content Location Removed. Successfully : ", 1);
		}
		try {
			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllBookmarks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Bookmarks not removed. Error : " + e.toString(),
					1);
		}
	}
}