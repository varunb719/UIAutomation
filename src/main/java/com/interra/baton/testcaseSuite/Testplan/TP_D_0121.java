package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_D_0121 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that while scheduling a file if check for “stay on current page” is enabled then file is verified successfully" +
		        "and the UI not redirected to tasks page instead it remains on same location.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0121");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public TP_D_0121(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0121", 1);
		/** Get folder path */
        String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3";
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
        /** Explore the file for verify */
		Folders.accessFolders().searchFilePathUsingBreadCrumb(filePath);
		/** Click on Verify */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Verify");
        /** Select 'Audio Test Plan' from the list */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Audio Test Plan"), 1);
        /** Click on check Box 'Stay on Current page' */
		TLM.accessTLM().addReport("Clicking on checkbox of 'Stay on Current page'", 1, "EQ",
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("CLICKONLABEL")), 1);
		/** click on verify button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");	
		/** validate 'verify' button is visible in Folder page*/
		WebElement verifyButton = SuiteUtility.accessSuiteUtility().getSpanWithclass("verifyComboBtnSpan");
		TLM.accessTLM().addReport(" [ REPORT | TP_D_0122 ] : After enable the check box of “Stay on Current Page”, user is retained on the same page, Verify button is visible in folder page .}", 1, "EQ",
				(verifyButton.getText().equals("Verify")) ? 1 : 0, 1);
		/** check file is scheduled or not **/
		Navigator.navigateTo("Tasks");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int file = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Main Hoon Don.mp3");
		TLM.accessTLM().addReport("[Report : Test] : File is Scheduled successfully",1, "EQ",file ,1);
		
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0121 ..... ", 1);
		
		/** Delete Task. */   
	     SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		
	}
}
