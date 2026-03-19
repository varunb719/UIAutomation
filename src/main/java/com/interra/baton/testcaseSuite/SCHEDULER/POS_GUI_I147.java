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

public class POS_GUI_I147 {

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
		attributeMap.put("SCENARIO","<Verify that in left pane tracks would be displayed "
				+ "with stream name and ID, folder names would not be displayed.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I147, POS_GUI_I144");
		attributeMap.put("SVN_REVISION","71526");
	}

	public POS_GUI_I147 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I147.",1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(Path + "/Baton Regression/BatonQA/StreamsforPriorityRegression"
				+ "/PackageFormat/MPEGDash/BTN-7168/SPE_The_International_Trailer/Trailer_.mpd","Global Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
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
		if(List1.toString().equals("[Trailer_video_Track 1.m4v, H264 Video (ID=1) Trailer_video_Track 1.m4v, Trailer_video_Track 2.m4v, H264 Video (ID=1) Trailer_video_Track 2.m4v, Trailer_video_Track 3.m4v, H264 Video (ID=1) Trailer_video_Track 3.m4v, Trailer_video_Track 4.m4v, H264 Video (ID=1) Trailer_video_Track 4.m4v, Trailer_video_Track 5.m4v, H264 Video (ID=1) Trailer_video_Track 5.m4v, Trailer_video_Track 6.m4v, H264 Video (ID=1) Trailer_video_Track 6.m4v, AAC Audio (ID=1) Trailer_audio_Track 8.m4a, AAC Audio (ID=1) Trailer_audio_Track 7.m4a]")){
			TLM.accessTLM().addReport("[REPORT | Testcase] :  left pane tracks would be displayed correctly with stream name and ID.",1,"EQ",1,1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] :  left pane tracks would be displayed correctly with stream name and ID.",1,"EQ",0,1);
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] :  In left pane tracks folder names not be displayed..",1,"EQ",result, 1);
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("para",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())){
			if(elem.getText().equals("MPEG Dash") 
					|| elem.getText().equals("MP4 File Trailer_video_Track 1.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 1.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 2.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 2.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 3.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 3.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 4.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 4.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 5.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 5.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 6.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 6.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 7.m4v") 
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 7.m4v")
					|| elem.getText().equals("MP4 File Trailer_video_Track 8.m4v")
					|| elem.getText().equals("H264 Video (ID=1) Trailer_video_Track 8.m4v")
						|| elem.getText().equals("AAC Audio (ID=1) Trailer_audio_Track 7.m4a")
						|| elem.getText().equals("MP4 File Trailer_audio_Track 7.m4a")
					){
				flag += 1 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct tab are present.." + flag ,1,"EQ",flag, 15);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I147.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		}

}

