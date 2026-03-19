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

public class POS_GUI_I145 {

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
		attributeMap.put("SCENARIO","<Verify that after profiling of package formats, name of package format is "
				+ "displayed in Profiler report and under this all the Container, Audio, Video nodes are displayed.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I145");
		attributeMap.put("SVN_REVISION","71526");
	}

	public POS_GUI_I145 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I145.",1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		/** Profile a file. **/
		Folders.accessFolders().profileTask(Path + "/Baton Regression/BatonQA/StreamsforPriorityRegression"
				+ "/PackageFormat/MPEGDash/BTN-7168/SPE_The_International_Trailer/Trailer_.mpd",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Trailer_.mpd");
		Browser.getBrowserInstance().delay(3);
		/************* Fine MVC Audio. *******************/
		ArrayList<String> List1  = new ArrayList<String>();
		int result = 1;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
    	WebElement tab = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tab)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
				if(elem.getText().contains("Trailer_video_Track") || elem.getText().contains("ID") ){
					List1.add(elem.getText());
				if(elem.getText().contains("SPE_The_International_Trailer")){
					result = 0;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] :  List1 : " +List1.toString(),1);
		if(List1.contains("Trailer_video_Track 1.m4v") && List1.contains("H264 Video (ID=1) Trailer_video_Track 1.m4v") && List1.contains("Trailer_video_Track 2.m4v")
				&& List1.contains("H264 Video (ID=1) Trailer_video_Track 2.m4v")){
			TLM.accessTLM().addReport("[REPORT | Testcase] :  left pane tracks would be displayed correctly with stream name and ID.",1,"EQ",1,1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] :  left pane tracks would be displayed correctly with stream name and ID.",1,"EQ",0,1);
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] :  In left pane tracks folder names not be displayed..",1,"EQ",result, 1);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I145.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}

