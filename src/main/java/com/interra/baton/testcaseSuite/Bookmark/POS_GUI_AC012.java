package com.interra.baton.testcaseSuite.Bookmark;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AC012 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that upon deletion of a FTP content location the bookmarks associated with are also deleted ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC012");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_AC012(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AC012 ..... ", 1);

		//Register a Shared location.
		TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "location");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getFTPIPAddress());
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");

		if (ContentLoc.accessContentLoc().isContentLocationExists("ftp://btngui@"+ map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		

		Folders.accessFolders().addBookMark(SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/H264");
		
		System.out.println( ".........." + SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/H264");

		int flag = 0;
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		System.out.println("INTERNALLIST ::::: " + internalList);
		if (internalList.contains("H264")) {
			flag += 1;
		}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :  Folder is book marked ............." + " .. ", 1,
				"EQ", flag, 1);
		
		
		//To delete the content location.
		String[] contentLocArr = { "ftp://btngui@"+SuiteUtility.accessSuiteUtility().getFTPIPAddress()};
		System.out.println("ftp://btngui@"+SuiteUtility.accessSuiteUtility().getFTPIPAddress());
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		
		//To check if the bookmark is deleted.
		int flag1 = 0;
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = Folders.accessFolders().VerifyFolderIsBookMarked();
		if (internalList1.contains("H264")) {
			flag1 += 1;
		}
		
		System.out.println("FLAG1 VALUE IS :::: " + flag1);

		this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] : BookMarked folder is deleted upon deletion of ftp  content location............." + " .. ", 1, "EQ",
				flag1, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC012 ..... ",1);
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "location");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getFTPIPAddress());
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");

		if (ContentLoc.accessContentLoc().isContentLocationExists("ftp://btngui@"+map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Content location already exists", 1);
		}
		else {
			ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
	}
}