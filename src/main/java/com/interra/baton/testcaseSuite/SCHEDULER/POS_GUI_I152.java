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

public class POS_GUI_I152 {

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
		attributeMap.put("SCENARIO","<Check that if wav files are present in the "
				+ "j2c folder those are picked properly and are profiled successfully.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I152");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I152 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I152.",1);
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		/** Profile a file. **/
		Folders.accessFolders().profileTask(Path + "/BatonQA/BatonTestingSetup"
				+ "/BatonQA/JIRA_Issues/btn-11901/000000.j2c",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("000000.j2c");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER").getElementObj())){
			if(elem.getText().equals("Elementary Audio Video Related files") 
					|| elem.getText().equals("JPEG2000 Video 000000.j2c") 
					|| elem.getText().equals("LPCM Audio 6_Channel_ID.wav") 
					|| elem.getText().equals("LPCM Audio 8_Channel_ID.wav") 
					|| elem.getText().equals("LPCM Audio Azimuth Problems (phase).WAV")){
				flag += 1 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct tab are present.." + flag ,1,"EQ",flag, 5);
		/** Close VR of profile task. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I152.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		}

}

