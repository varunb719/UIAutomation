package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0122 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that option of “stay on current page” is present if we schedule a file from Smart folder");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0122");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public TP_D_0122(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0122", 1);
		// Register a smart folder
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/TP_D_0122";

		File file = new File(path);
		if (!file.exists()) {
			file.mkdirs();
		}
         
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			return;
		}

		/** copy file to Smart Folder */
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP3/Main Hoon Don.mp3", path);
		/** Navigate to Folder and select file from registered smart Folder */
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().searchFilePathUsingBreadCrumb(path + "/Main Hoon Don.mp3");
		/** Click on Verify */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Verify");
		/** Click on Customize option on popup */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Customize");
        /** Select TestPlan */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Audio Test Plan"), 1);
        /** Click on check box 'Stay on Current page' */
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
		int filename = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Main Hoon Don.mp3");
		TLM.accessTLM().addReport("[Report : Test] : File is Scheduled successfully",1, "EQ",filename ,1);
		


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0122 ..... ", 1);
		
		/** Delete folder */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/TP_D_0122";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		/** Delete Smart Folder */
		 SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
