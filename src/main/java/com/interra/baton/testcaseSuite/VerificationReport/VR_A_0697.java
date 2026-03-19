package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0697 {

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
		attributeMap.put("SCENARIO","<Verify that, on fresh Baton setup, "
				+ "32bit EXE will be launched if only Cinavia log is enabled in the testplan>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0697");
		attributeMap.put("SVN_REVISION","68324");
	}

	public VR_A_0697 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0697.",1);
		Testplan.accessTestplan().importTestplan("Cinavia Watermark log.xml");
		// Clean Project Directory. 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		/**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Cinavia Watermark log");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/StreamsforQualityChecks/"
					+ "Audio Quality Checks/Node Specific/Nielsen/nielsen-video_stereo_tamN2_9010PC.ts");	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		int result = 0;
		String path = "";
		File file1 = new File(oldDir);
		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("nielsen-video_stereo_tamN2_9010PC_ts")) {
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
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 64bit EXE will be launched if only Cinavia log is enabled in the testplan", 1,"EQ", result, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0697.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Cinavia Watermark log");
		}

}
