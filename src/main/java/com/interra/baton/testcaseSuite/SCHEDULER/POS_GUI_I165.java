package com.interra.baton.testcaseSuite.SCHEDULER;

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

public class POS_GUI_I165 {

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
		attributeMap.put("SCENARIO","<Check that 4K files can be profiled successfully.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I165");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I165 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I165.",1);
		// TODO : This file is not present.
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		Folders.accessFolders().profileTask(Path + "\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-12444\\Fox_Logo_IMF_Full_Range_Stereo\\"
				+ "Fox_Logo_IMF_Full_Range_Stereo.mxf",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/** Open Verification Report. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Fox_Logo_IMF_Full_Range_Stereo.mxf");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER").getElementObj())){
			if(elem.getText().equals("MXF") || elem.getText().equals("Motion JPEG2000 Video (ID=2,Parent=1)") ){
				flag += 1 ;
				
			}

		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct tab are present.." + flag ,1,"EQ",flag, 2);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I165.",1);
        SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}

