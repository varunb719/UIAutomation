package com.interra.baton.testcaseSuite.Profiler;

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

public class POS_GUI_W262 {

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
		attributeMap.put("SCENARIO","<Verify that Dolby-E is detected on profiling a file.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W262");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W262 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W262.",1);
//		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
		String Path = SuiteUtility.accessSuiteUtility().get88Location()+ "/JiraStreamArchive/BTN/Upto_2018/Canal+/BTN-14744/MIT_SD_D10_Chenille.mxf";
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path ,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("MIT_SD_D10_Chenille.mxf");
		Browser.getBrowserInstance().delay(3);
		/************* Fine DolbyE Audio. *******************/
		int count =0;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
    	WebElement tab = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", tab)){
			if(elem.getText().contains("DolbyE Audio")){
				count++;
			}
		}
		if(count>0){
			TLM.accessTLM().addReport("[REPORT | Testcase] :  Baton is showing "+ count +" DolbyE Audio nodes inside the profiled file.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] :  Baton is showing "+ count +" DolbyE Audio nodes inside the profiled file.",1,"EQ",0, 1);
		}
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W262.",1);
		/** Delete all Scheduled Profile.*/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
