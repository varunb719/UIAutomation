package com.interra.baton.testcaseSuite.Alerts;

import io.restassured.response.Response;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F485 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String[]> map1;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that user can edit the color of different severity and it is reflected properly in PDF reports dumped from SF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F485");
	}

	public POS_GUI_F485(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F485", 1);
		String mpegfile =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		
		String resp = RestApiCaller.accessRestApiCaller().importReportTemplate("Color_Template", true);
		System.out.println(resp);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Smart folder Scheduling file. **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_F485");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SuiteUtility.accessSuiteUtility().filecopy(mpegfile, path);
 
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "POS_GUI_F485", "SmartFolder REST API", null).getBody().asString())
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
		innerMap2.put("qc", new String[] { "ALLTypeSeverityTP", "normal", "", "" });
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
		
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
 
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).contains("CSM_MultitaskingKids.mpg")) {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled.. ..", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled...", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mpegfile, "Task", "Color_Template");
//		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
//        System.out.println("Content Details : ");
//        for (String m : contentDetails.keySet()) {
//            System.out.println(m.toString());
//        } 
//        System.out.println(contentDetails);
        List<Map<String, String>> colorInfoList = RMLParser.accessRMLParser().getParaTextAndColor(rml_filename);
        System.out.println(colorInfoList);
        HashMap<String, Integer> colorMatchMap = new HashMap<>();
        for (Map<String, String> m : colorInfoList) {
            if(m.get("text").equals("Warning") && m.get("textColor").equals("#008000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Serious") && m.get("textColor").equals("#0000ff")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Info") && m.get("textColor").equals("#800080")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Fatal") && m.get("textColor").equals("#ff0000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
        }
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F485 ] : After editing the color of different severity and it is reflected properly in PDF reports...",
				1, "EQ",colorMatchMap.keySet().size() , 4);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F485 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Color_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {	}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_F485"));
	}
}
