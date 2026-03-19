package com.interra.baton.testcaseSuite.Negative;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_B003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"<Verify that �location� edit field follows windows properties regarding the file of folder name.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_B003");
		attributeMap
		.put("SVN_REVISION",
				"71928");
	}

	public NEG_GUI_B003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_B003 ..... ",1);
		String path = "C:\\@&()+_-";
		File file = new File(path);
		if (!file.exists()) {
			if (file.mkdir()) {
				System.out.println("Directory is created!");
			} else {
				System.out.println("Failed to create directory!");
			}
		}
		/*** Register a Local  location, ***/
		map = new TreeMap<String, String>();
		map.put("Location *",path);
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		
		/***   Verify the toaster Message  ***/
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Success");
		this.objBrowser.objTLM.addReport(" [ REPORT | CONTENTLOC ] : Baton application allow the user to register two Local Content Location with special charcaters"+ " .. ", 1, "EQ",flag, 1);
		
		/**Verify Location Not register with Characters given  \*?/<> */
		String path1 = "C:\\\\*?/<>";
		
		/*** Register a Local  location  ***/
		map = new TreeMap<String, String>();
		map.put("Location *",path1);
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		
		/***  Verify the toaster Message ***/
		flag = 0;
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location. Exception: The location 'C:\\*?\\<>' does not exist on Baton Server");
		this.objBrowser.objTLM.addReport(" [ REPORT | CONTENTLOC ] : Baton application does not allow the user to register Content Location with not allowed characters" + " .. ", 1, "EQ",flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_B003 ..... ",1);
		String path="C:\\@&()+_-";
		String [] contentLoc={path+" on "+SuiteUtility.accessSuiteUtility().getSystemName()};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		File file = new File(path);
		TLM.accessTLM().addReport("Deleting folder ",1, "EQ",file.delete()?1:0,1);
	}
}
