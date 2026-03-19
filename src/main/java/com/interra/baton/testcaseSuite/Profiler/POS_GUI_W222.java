package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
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

public class POS_GUI_W222 {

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
		attributeMap.put("SCENARIO","<Verify that user is able to profile any image file.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W222");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W222 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W222.",1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		//String Path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath();
		/************* Delete Extension. *******************/
		ArrayList<String> Ext = new ArrayList<String>();
		Ext.add("jpg");
		Folders.accessFolders().deleteIgnoredFiles(Ext);
		/************* Profile a file. *******************/
		Profiler.accessProfiler().gotoProfiler();
		Folders.accessFolders().profileTask(Path + File.separator+"Baton Regression"+File.separator+"BatonQA"+File.separator+"StreamsforPriorityRegression"+File.separator+"v6.0"+File.separator+"Images"
				+File.separator+"BillBrown_Static_300x250_Brakes_V3.jpg",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Open Verification Report. *******************/
		Profiler.accessProfiler().gotoProfiler();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("BillBrown_Static_300x250_Brakes_V3.jpg");
		Browser.getBrowserInstance().delay(3);
		/************* Close Verification Report. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W222.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Add Extension. *************************/
		Folders.accessFolders().addPatternExtension("jpg", "Extension");
		}

}
