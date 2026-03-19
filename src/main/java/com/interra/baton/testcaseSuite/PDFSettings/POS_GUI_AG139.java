package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG139 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Title name with unicode characters enter error comment in unicode characters.\r\n"
				+ "-When User title in unicode characters.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG139");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_AG139(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG139.",	1);
		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","OªUª¡≪￡￥");
		map.put("Login ID *","OªUª¡≪￡￥");
		map.put("Password *","admin");
		map.put("Confirm Password *","admin");
		RestApiCaller.accessRestApiCaller().addUserAccount(map, null);
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "OªUª¡≪￡￥");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("System Administrator", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Roles);
		data.put("Login ID", LoginID);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		/* Pre-requisite: files should be scheduled */
		/** Schedule a file. **/
		String Path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(Path, "Material eXchange Format (MXF) Test Plan", "none");
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		ReportComment("OªUª¡≪￡￥", "admin");
		
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(20);
		Map<String, List<List<String>>> data1 = new TreeMap<String, List<List<String>>>();
		String pdfFilePath = downloadFolderPath + File.separator + "10 minutes_mxf.pdf";
		int flag = 0;
		try {
			data1 = SuiteUtility.accessSuiteUtility().extractTablesToJson(pdfFilePath);
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
		}
		for (String key : data1.get("table_29").get(1)) {
			System.out.println(key);
			if(key.contains("'OaUa¡≪£¥' : OaUa¡≪£¥")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG139 ] : error description should is showing with all users comment  ...", 1, "EQ",  flag, 1);
	}
	
	
	public void ReportComment(String user, String pwd) {
		master.UI_REST = "UI";
		/* 1. Login in Baton with Admin/Planner/User/Viewer */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, pwd, 1);
		Navigator.navigateTo("TASKS");
		/** Starting Review in VR. **/
		Browser.getBrowserInstance().delay(3);
		/* 2. Open VR */
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Ignore error and add comment. **/
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data1.put("comment", "OªUª¡≪￡￥");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG139.",1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
		String [] user = {"OªUª¡≪￡￥"};
		JSONObject payload = new JSONObject();
		payload.put("usernames", user);
		RestApiCaller.accessRestApiCaller().deleteUserGroups(payload, null, "Users");
     }

}
