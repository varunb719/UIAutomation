package com.interra.baton.testcaseSuite.Negative;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
public class NEG_GUI_B004 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton application fails to register a folder when user try to register a folder with invalid path on local  drive   >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_B004");
		attributeMap.put("SVN_REVISION","64784");
	}

	public NEG_GUI_B004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_B004 ..... ",1);
		/*** Register a  Wrong Local  location,  ***/
		map = new TreeMap<String, String>();
		map.put("Location *","C:\\LocalLocation");
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		/*** The toaster message will be "Unable to register the content location. ion:" ***/
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location. Exception: The location 'c:\\locallocation' does not exist on Baton Server");
		TLM.accessTLM().addReport(" [ REPORT | Negative ] : Baton application fails to register a folder when user try to register a folder with invalid path on local  drive.............."+ " .. ", 1, "EQ",flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_B004 ..... ",1);
	}
}
