package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S599 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that EBU codes should be disabled by default");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S599");
	}

	public POS_GUI_S599(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S599", 1);
		ArrayList<String> TPNameArr = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\MXF_AllLogsFeatureEnabled.xml";
		TPNameArr.add(TPName);
		
		JSONObject objConfig = new JSONObject();
		objConfig.put("EBUCodeOption", true);
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objConfig);
		
		RestApiCaller.accessRestApiCaller().importTestplan(TPNameArr, null);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "Copy_Template", "copy",
				null);
		
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"MXF_AllLogsFeatureEnabled","Normal");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(mediaFilePath, null);
		
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Copy_Template");
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		for (String key : contentDetails.keySet()) {
		    if (key.contains("Video Description Errors")) {
		        ArrayList<?> list = (ArrayList<?>) contentDetails.get(key);
		        for (Object item : list) {
		            if (item instanceof Map<?, ?> map) {
		            	TLM.accessTLM().addReport(
		        				" [ Settings | POS_GUI_S581 ] : Total column is not showing [EBU codes]  ...", 1, "EQ", map.keySet().contains("EBU codes") ? 1: 0, 0);
		            	break;
		            }
		        }
		    }
		}
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility()
				.readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		System.out.println(xlsDataMap);
		int flag = 0;
		for (Integer num : xlsDataMap.get("MPEG2 Video(2)(2)").keySet()) {
			for (int i = 0; i < xlsDataMap.get("MPEG2 Video(2)(2)").get(num).size(); i++) {
				if(xlsDataMap.get("MPEG2 Video(2)(2)").get(num).get(i).toString().equals("EBU codes")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S581 ] : Column is not showing [EBU Codes]  ...", 1, "EQ", flag, 0);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S599 ..... ", 1);
		JSONObject objConfig = new JSONObject();
		objConfig.put("EBUCodeOption", false);
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objConfig);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null); 	 
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("MXF_AllLogsFeatureEnabled", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}
}
