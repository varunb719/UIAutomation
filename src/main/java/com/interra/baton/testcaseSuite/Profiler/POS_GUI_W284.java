package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W284 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that after profiling of Nested HLS files, name of package format is displayed in Profiler report and under this all the Container, Audio, Video nodes are displayed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W284");
	}

	public POS_GUI_W284 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W284.",1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		
		
		String mediaFilePath = Path + File.separator + "Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\v5.0.2_streams\\Nested_HLS\\BBB HLS 50 sec\\BBB HLS 50 sec\\bbb_01_HLS_50sec_Index.m3u8";
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(mediaFilePath,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Profile", "Baton Default Report");
		String taskID = RestApiCaller.accessRestApiCaller().getIDOfProfile(mediaFilePath, null);
		JSONObject jsonResponse = RestApiCaller.accessRestApiCaller().getVR_content_hierarchy(taskID);
		
		// start from treeData.items
		Set<String> allNames = new HashSet<>();
		jsonResponse.getJSONObject("treeData")
		    .getJSONArray("items")
		    .forEach(item -> this.collectNames((JSONObject) item, allNames));

		// 🔍 Print / store
		String [] Arr = {"H264 Video (ID=2064) bbb_01_HLS_50sec_index0.m3u8",
				"H264 Video (ID=2064) bbb_01_HLS_50sec_index3.m3u8",
				"AAC Audio (ID=2068) bbb_01_HLS_50sec_index2.m3u8", 				
				"MPEG2 Transport", "bbb_01_HLS_50sec_index2.m3u8",
				"HTTP Live Streaming",
				"AAC Audio (ID=2068) bbb_01_HLS_50sec_index1.m3u8",
				"bbb_01_HLS_50sec_index0.m3u8",
				"AAC Audio (ID=2068) bbb_01_HLS_50sec_index0.m3u8",
				"AAC Audio (ID=2068) bbb_01_HLS_50sec_index3.m3u8",
				"Container",
				"bbb_01_HLS_50sec_index3.m3u8",
				"H264 Video (ID=2064) bbb_01_HLS_50sec_index1.m3u8",
				"H264 Video (ID=2064) bbb_01_HLS_50sec_index2.m3u8",
				"bbb_01_HLS_50sec_index1.m3u8",
				"Program ID = 1"};
		int flag = 0;
		for (String keys : Arr) {
			if(allNames.contains(keys)) {
				flag += 1;
			}
		}
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S597 ] : XLS is showing  [Apple ProRes 422 HQ Video].....", 1, "EQ",
				Arr.length == flag ? 1 : 0, 1);
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		String[] PDFData = {"HTTP Live Streaming",
							"MPEG2 Transport bbb_01_HLS_50sec_index0.m3u8",
							"MPEG2 Transport bbb_01_HLS_50sec_index1.m3u8",
							"MPEG2 Transport bbb_01_HLS_50sec_index2.m3u8",
							"MPEG2 Transport bbb_01_HLS_50sec_index3.m3u8",
							"H264 Video (ID=2064) bbb_01_HLS_50sec_index0.m3u8",
							"H264 Video (ID=2064) bbb_01_HLS_50sec_index1.m3u8",				
							"H264 Video (ID=2064) bbb_01_HLS_50sec_index2.m3u8",
							"H264 Video (ID=2064) bbb_01_HLS_50sec_index3.m3u8",
							"AAC Audio (ID=2068) bbb_01_HLS_50sec_index0.m3u8",
							"AAC Audio (ID=2068) bbb_01_HLS_50sec_index1.m3u8",
							"AAC Audio (ID=2068) bbb_01_HLS_50sec_index2.m3u8",
							"AAC Audio (ID=2068) bbb_01_HLS_50sec_index3.m3u8"};
		int pdf_flag = 0;
		for (String keys : PDFData) {
			for (String pdfKey : tableOfContents.keySet())
			if(pdfKey.contains(keys)) {
				pdf_flag += 1;
			}
		}
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S597 ] : PDF is showing  [all the data].....", 1, "EQ",
				PDFData.length == pdf_flag ? 1 : 0, 1);
		
		RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(mediaFilePath, "XLS");
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility()
				.readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S597 ] : XLS is showing  [Apple ProRes 422 HQ Video].....", 1, "EQ",
				xlsDataMap.containsKey("HTTP Live Streaming") ? 1 : 0, 1);
	}

	
	public void collectNames(JSONObject node, Set<String> names) {
        if (node.has("name") && !node.isNull("name")) {
            names.add(node.getString("name"));
        }
        if (node.has("children")) {
            JSONArray children = node.getJSONArray("children");
            for (int i = 0; i < children.length(); i++) {
                collectNames(children.getJSONObject(i), names);
            }
        }
    }
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W284.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
