package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_A_729 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify on one content location: Verify that user can select multiple errors in the criteria and the criteria works fine.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_729");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_729(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_729.", 1);
		
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("SF_A_729");
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_729");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_729_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDemoStreams/People/Demo1_color_blackb_blackf-freeze-silence-tone/People_color-blackb-blackf-freeze-silence-tone.mxf", path);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDemoStreams/People/Demo4_contr-rgb-vidsig/People_rgb-vidsig-level.ts", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDemoStreams/People/Demo2_blocki-blurri-bright/People_blocki-blurri-bright-loud.vob", path);
		
		
		
		
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_729", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		Response response_Filters = null;

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[] { "SF_A_729", "normal", "", "" });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Pre QC", null);
		if (response_Filters.getStatusCode() != 200) {
			TLM.accessTLM().addReport(
					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
							+ response_Filters.getBody().asString(),
					1, "EQ", 0, 1);
			return;
		}

		 /**
		   * Now Post QC
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innermap= new TreeMap<String, String[]>();
		  innerMap1= new TreeMap<String, String[]>();
		  innerMap2= new TreeMap<String, String[]>();
		  innermap.put("Filter Name", new String[]{"Test Post"});
		  outermap.put("Basic Information", innermap);
		  innerMap1.put("QC Options", new String[]{"Errors","is in","Silence","Color Gamut"});	
		  outermap.put("Criteria selection:", innerMap1);
		  innerMap2.put("Move", new String[]{moveLocation});
		  outermap.put("Perform this action", innerMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");


		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 3) {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled.. ..", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled...", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		list.clear();
		int count = 0;
		int flag = 0;
		while (count < 10) {
			List<String> originalist = new ArrayList<String>();
			originalist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> moveReportlist = new ArrayList<String>();
			moveReportlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)",
					"pattern");
			if (moveReportlist.size() == 2 && originalist.size() == 1 
				&& moveReportlist.contains("People_color-blackb-blackf-freeze-silence-tone.mxf") 
				&& moveReportlist.contains("People_blocki-blurri-bright-loud.vob")
				&& originalist.contains("People_rgb-vidsig-level.ts")
					) {
				
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : Move Operation is working fine ....." + " .. ", 1, "EQ",
				flag == 1 ? 1 : 0, 1);

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_729", 1);
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e){

		}

		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_729"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_729_moveLocation"));
		
	}
}

