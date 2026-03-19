package com.interra.baton.testcaseSuite.Unicode;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_POS_GUI_Y003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Search on the basis of Stream name when stream name is in Unicode chars >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_Y003");
		attributeMap.put("SVN_REVISION","71047");
	}

	public UNICODE_POS_GUI_Y003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// TODO search not working
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_Y003.",1);
		// Schedule a few files.
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/UniCodeMP3/¥«¹«§.mxf","Material eXchange Format (MXF) Test Plan" ,"Low");
		// Wait for finish.
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// Goto task page.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		// Enter value in search box.
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(elem.getAttribute("class").equals("searchinput")){
				// Search stream name.
				elem.sendKeys("¥«¹«§.mxf");
				elem.sendKeys(Keys.ENTER);
				break;
				}
			}
		// Validation.
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			try{
				if(elem.getText().contains("¥«¹«§")){
					this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file get searched.", 1, "EQ",1,1);
					}
				}catch(Exception e){}
			}
			
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_Y003.",1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
