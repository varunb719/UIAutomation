package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

public class SF_A_1002 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in Smart Folder PDF is dumped according to the Report template having Logo, Footer text selected");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_1002");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_1002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_1002.", 1);
		
		
		String logofilepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"batonDump"+ File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64.jpg";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Detail_Report_Copy", "copy", null);
		
		
		JSONObject jsonLogo = new JSONObject();
		jsonLogo.put("caption", "Tom_AllQualityErr64");
		jsonLogo.put("logofilepath", logofilepath);
		
		RestApiCaller.accessRestApiCaller().updateLogoImageInReportTemplate(jsonLogo);
		
		JSONObject json = new JSONObject();
		json.put("footer_text", "InterraCompanyFooter");
		json.put("logo_image_caption", "Tom_AllQualityErr64");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Detail_Report_Copy", json);
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1002");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copyReportLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1002_copyReport");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReportLocation);
		

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_1002", "SmartFolder REST API", null).getBody().asString())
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
		innerMap2.put("qc", new String[] { "Global Test Plan", "normal", "", "" });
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

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Copy Report", new String[] { "PDF", copyReportLocation, "Detail_Report_Copy" });
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).contains("Shakira.mp4")) {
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
			List<String> copyReportlist = new ArrayList<String>();
			copyReportlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReportLocation), "(.*)",
					"pattern");
			if (copyReportlist.size() == 1 && originalist.size() == 1) {
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Copy Report Operation is working fine ....." + " .. ", 1, "EQ",
				flag == 1 ? 1 : 0, 1);
		
		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(path+"/Shakira.mp4", "Task", "Detail_Report_Copy");
        Map<String, Map<String, List<String>>> parseTemplatesData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
        System.out.println(parseTemplatesData);
        
        TLM.accessTLM().addReport(
				" [ SmartFolders | SF_A_1002 ] : Footer is  dispalyed in PDF...",
				1, "EQ",parseTemplatesData.get("coverPage").get("images").size() == 3 ? 1: 0, 1);
		TLM.accessTLM().addReport(
				" [ ALERTS | SF_A_1002 ] : Logo is displayed in PDF...",
				1, "EQ",parseTemplatesData.get("normalPage").get("drawStrings").size() == 2 && parseTemplatesData.get("normalPage").get("drawStrings").contains("InterraCompanyFooter") ? 1: 0, 1);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_1002", 1);
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Detail_Report_Copy", null);
		} catch (Exception e){

		}
		
		try {
			JSONObject json = new JSONObject();
			json.put("caption", "Tom_AllQualityErr64");
			RestApiCaller.accessRestApiCaller().deleteUploadedLogo(json);
		} catch (Exception e){

		}

		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1002"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1002_copyReport"));
	}
}

