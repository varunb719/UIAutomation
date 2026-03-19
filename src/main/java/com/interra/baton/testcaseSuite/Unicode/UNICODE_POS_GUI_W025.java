package com.interra.baton.testcaseSuite.Unicode;

import java.awt.AWTException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class UNICODE_POS_GUI_W025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that application schedules the files through Profiler successfully using â€œGo to Folderâ€� option if content location and folder name is in Unicode characters.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_W025");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public UNICODE_POS_GUI_W025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws AWTException *
	 ************************/
	public final void executeTestcase() throws AWTException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_W025", 1);
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *",
				SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/뮻호뮻호");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			/** Register a Shared location */
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ "/BatonDump/TestStreams/UniCodeMP3/";
		String Location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/뮻호뮻호/";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Path, Location);

		/** UNICODE_POS_GUI_W025 **/
		/******************** Profile a file ********************/
		Browser.getBrowserInstance().delay(4);;
		Folders.accessFolders().profileTask(Location + "¥«¹«§.mxf", new String[] { "ALL" });
		Browser.getBrowserInstance().delay(20);
		Profiler.accessProfiler().gotoProfiler();
		//Browser.getBrowserInstance().delay(20);
		int flag = 0;
		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb = parse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			System.out.println(elem.getText().trim());
			if (elem.getText().trim().equals("¥«¹«§.mxf")) {
				flag = 1;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(
				" REPORT | TestCases ] : Unicode File Profiled Successfully From Unicode Folder", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_W025.", 1);
		String Location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/뮻호뮻호";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Location);
		/********************
		 * Delete Profile files..
		 ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();

	}

}
