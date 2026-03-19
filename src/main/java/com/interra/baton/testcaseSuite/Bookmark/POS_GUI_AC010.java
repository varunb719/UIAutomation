package com.interra.baton.testcaseSuite.Bookmark;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AC010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that upon deletion of a local content location the bookmarks associated with are also deleted");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC010, POS_GUI_AC011");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_AC010(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AC010 ..... ", 1);

		
		String path = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
	//	   \\192.168.4.41\BatonGuiAutomation_SHARED\BatonDump\TestStreams
		// Register a Shared location.
		TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "location");
		map.put("Location *", "\\\\"+path+File.separator+"BatonGuiAutomation_SHARED"+File.separator+"BatonDump"+File.separator+"TestStreams");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
//		map.put("Location *", "//192.168.5.74//TestStreams");
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		}
		else {
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		Folders.accessFolders().addBookMark("\\\\"+path+File.separator+"BatonGuiAutomation_SHARED"+File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"MXF");

		int flag = 0;
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		
		System.out.println("INTERNALLIST ::::: " + internalList);
		if (internalList.contains("MXF")) {
			flag += 1;
		}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :  Folder is book marked ............." + " .. ", 1,
				"EQ", flag, 1);
		
		
		//To delete the content location.
		String[] contentLocArr = { "\\\\"+path+File.separator+"BatonGuiAutomation_SHARED"+File.separator+"BatonDump"+File.separator+"TestStreams" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		
		//To check if the bookmark is deleted.
		int flag1 = 0;
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = Folders.accessFolders().VerifyFolderIsBookMarked();
		if (internalList1.contains("MXF")) {
			flag1 += 1;
		}
		
		System.out.println("FLAG1 VALUE IS :::: " + flag1);

		this.objBrowser.objTLM.addReport(
				"BookMarked folder is deleted upon deletion of content location............." + " .. ", 1, "EQ", flag1,
				0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC010 ..... ",1);
	}
}