package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0190 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Re-run post QC action is available to other users too if one user has submitted the review.");
		attributeMap.put("JIRA_ID", "BTN-28449");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0190, VR_F_0191");
		attributeMap.put("SVN_REVISION", "63609");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0190(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0190.", 1);

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();

		String moveLocation = SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/play_1";

		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> sf_map= new TreeMap<String, String[]>();
		sf_map.put("Path",new String[]{path});
		sf_map.put("Name:",new String[]{ "VR_F_0190"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(sf_map);
		
		//**
		  //Change the Smart folder to Advance mode
		 //*
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		//**
		  //Adding the Pre QC condition
		 //*
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "CopyPREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Audio Test Plan", "4", "Urgent" });
		outermap.put("Perform this action", inneMap2);
		
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		//**
		 // Post QC
		 //**
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "CopyPOSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Err_Omkara.mp3",path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("planner", "planner", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().gotoProfiler();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");

		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");

		VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

//		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("admin", "admin", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");

		int flag = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb = Elemantparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			try {
				if (elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Re-Run Post QC Actions"))) {
					flag = 1;
					break;
				}
			} catch (Exception e) {
			}
		}
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Re-Run Post QC Actions successfully found for the planner login ..... ",
				1, "EQ", flag, 1);
		
		
		/** POS_GUI_R1084 **/
		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("viewer", "viewer", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");

		flag = 0;
		Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		wb = Elemantparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			try {
				if (elem.getText().equals("Re-Run Post QC Actions") && elem.isDisplayed()) {
					flag = 1;
					break;
				}
			} catch (Exception e) {
			}
		}
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Re-Run Post QC Actions successfully not found for the viewer login ..... ",
				1, "EQ", flag, 0);
		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("admin", "admin", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/ 
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for VR_F_0190.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
	}
}