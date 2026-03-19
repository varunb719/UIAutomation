package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I209 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that MVC files are scheduled properly and used 64 bit exe>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I209");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I209 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I209.", 1);
		// Clean Project Directory.
		String oldDir = "C:/Baton/projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(Path+"/MVCBitstreams/MVC_Inside_TPT/Panasonic/00001.MTS","Global Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		int result = 0;
		String path = "";
		File file1 = new File(oldDir);
		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("00001_MTS")) {
					path = oldDir + "/" + name;
					BufferedReader br = null;
					try {
						String sCurrentLine;
						br = new BufferedReader(new FileReader(path + "/log.txt"));
						while ((sCurrentLine = br.readLine()) != null) {
							if (sCurrentLine.contains("C:\\Baton\\Bin\\Win64\\CheckerApplication.exe")) {
								result = 1;
								break;
							}
						}
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : MVC files are profiled properly and used 64 bit exe.", 1,"EQ", result, 1);
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("00001.MTS");
		/** Close VR of profile task. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I209.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		}

}
