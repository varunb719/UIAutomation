package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S596 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Report comments should be shown along with verification summary");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S596");
	}

	public POS_GUI_S596(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S596", 1);
		ArrayList<String> TPNameArr = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\MXF_AllLogsFeatureEnabled.xml";
		TPNameArr.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TPNameArr, null);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Copy_Template", "copy",
				null);

		JSONObject changeMap = new JSONObject();
		JSONObject innerMap = new JSONObject();
		innerMap.put("Error Comments", true);
		changeMap.put("exclude_from_pdf_and_xls", innerMap);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);

		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath, "MXF_AllLogsFeatureEnabled", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Ignore error and add comment. **/
		HashMap<String, String> data1 = new HashMap<String, String>();
		data1.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data1.put("comment", "New Comment");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);

		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Copy_Template");
		Map<String, Object> tableOfContents = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		try {
			for (String key : tableOfContents.keySet()) {
				if(key.contains("Video Description Errors")) {
					ArrayList<?> list = (ArrayList<?>) tableOfContents.get(key);
			        for (Object item : list) {
			            if (item instanceof Map<?, ?> map) {
			            	System.out.println(map.get("Description").toString());
			            	if(map.get("Description").toString().equals("The chroma format of the video is 4:2:2.Specified criteria: Report as Serious if 'Chroma Format' is not 4:2:0.")) {
			            		TLM.accessTLM().addReport(
				        				" [ Settings | POS_GUI_S581 ] : Description is showing   ...", 1, "EQ", 1, 1);
			            	}
			            }
			        }
					
				}
			}
		}catch(Exception e) {}

		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility()
				.readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		System.out.println(xlsDataMap.get("MPEG2 Video(2)(2)"));
		int flag = 0;
		for (Integer num : xlsDataMap.get("MPEG2 Video(2)(2)").keySet()) {
			for (int i = 0; i < xlsDataMap.get("MPEG2 Video(2)(2)").get(num).size(); i++) {
				if(xlsDataMap.get("MPEG2 Video(2)(2)").get(num).get(i).toString().equals("The chroma format of the video does not match the specified criteria.")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S596 ] : XLS is showing  [The chroma format of the video does not match the specified criteria.]without comment.....", 1, "EQ",
				flag, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S596 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("MXF_AllLogsFeatureEnabled", null);
	}
}
