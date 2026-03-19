package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_A037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Content Location Name is unique and is not similar for any 2 content locations");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A037");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A37 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "UNCA037");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator+"CC Streams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A037 ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		//To again register the location.
		map = new TreeMap<String, String>();
		map.put("Name *", "UNCA037");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator+"AVIStreams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Content Location with same name already exists");
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A037 ] : Content Location name should be unique ........ ", 1, "EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A037 ..... ", 1);
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedStreamPath()+File.separator+ "CC Streams" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}