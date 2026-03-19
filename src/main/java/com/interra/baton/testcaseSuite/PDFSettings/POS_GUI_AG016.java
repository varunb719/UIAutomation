package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG016 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	WebDriver driver = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that footer text edit box can accept combination of alphanumeric char with special car successfully");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG016");
		attributeMap.put("SVN_REVISION", "84604");
	}

	public POS_GUI_AG016(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG016", 1);
		String logo_folder = SuiteUtility.accessSuiteUtility().getLocalDumpPath()  + "batonDump"+ File.separator + "Bitmap"+ File.separator +"logos";
		File folder = new File(logo_folder);
        File[] files = folder.listFiles();
		for (File file : files) {
            System.out.println(file.getName());
            Integer statusMsg = RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", file.getAbsolutePath());
            System.out.println(statusMsg);
            TLM.accessTLM().addReport("[Testcase | POS_GUI_AG016] : Setting is successfully saved with ["+file.getName()+"]", 1,"EQ", statusMsg==200 ? 1: 0, 1);
            Browser.getBrowserInstance().delay(2);
            
        }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG016 ..... ", 1);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
	}

}
