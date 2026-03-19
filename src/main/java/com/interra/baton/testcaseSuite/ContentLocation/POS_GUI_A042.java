package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_A042 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error is reported if wrong credentials are provided while Registering Shared Content location");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A042");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A042(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A042 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "sharedLocatioN");
//		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams");
		map.put("Location *",  SuiteUtility.accessSuiteUtility().get88Location());
		map.put("Login", "batonQA12");
		map.put("Password", "B@70nQ@D#c17");
		
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(SuiteUtility.accessSuiteUtility().get88Location(), null);
		
			
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
		
		Browser.getBrowserInstance().delay(2);
		
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location.");
				
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A042 ] : Error message found on providing wrong credentials ....... ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A042 ..... ", 1);
		TreeMap<String, String> contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "SharedLocation1");
		contentLoc.put("Login", "media");
		contentLoc.put("Password", "CMmzG^t6HUhw");
		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().get88Location()).toString());
		
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", contentLoc, 1);
		
		
	}
}