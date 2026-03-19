package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S626 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in PDF Report “Start Timecode” column should be there instead of the “Timecode” column."
				+ "Verify that in XLS Report “Start Timecode” column should be there instead of the “Timecode” column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S626, POS_GUI_S627");
	}

	public POS_GUI_S626(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S626", 1);
		ArrayList<String> TPNameArr = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\MXF_AllLogsFeatureEnabled.xml";
		TPNameArr.add(TPName);
		
		RestApiCaller.accessRestApiCaller().importTestplan(TPNameArr, null);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "Copy_Template", "copy",
				null);
		
		Object data = RestApiCaller.accessRestApiCaller().GetGivenReportTemplateData("Copy_Template");
		ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = null;
		try {
			rootNode = mapper.readTree(data.toString());
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		int flag1 = 0;
        // Navigate to "message"
        JsonNode messageNode = rootNode.get("message");
        if (messageNode.get("get_configured_template_columns").isArray()) {
            for (JsonNode node : messageNode.get("get_configured_template_columns")) {
        		if(node.asText().equals("Start TimeCode")) {
        			flag1 += 1;
        			break;
        		}
        	}
        }
        
		TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S626 ] :  Column timeCode is showing in SMPTE in PDF ...", 1, "EQ", flag1 , 1);
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"MXF_AllLogsFeatureEnabled","Normal");

		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Copy_Template");
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		for (String key : contentDetails.keySet()) {
		    if (key.contains("Video Description Errors")) {
		        ArrayList<?> list = (ArrayList<?>) contentDetails.get(key);
		        for (Object item : list) {
		            if (item instanceof Map<?, ?> map) {
		            	TLM.accessTLM().addReport(
		        				" [ Settings | POS_GUI_S581 ] :  Column timeCode is showing in SMPTE in PDF ...", 1, "EQ", map.get("Start").equals("00:00:00:00") ? 1: 0, 1);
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
				if(xlsDataMap.get("MPEG2 Video(2)(2)").get(num).get(i).toString().equals("00:00:00:00")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S581 ] : Column timeCode is showing in SMPTE in XLS...", 1, "EQ", flag, 1);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S626 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null); 	 
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("MXF_AllLogsFeatureEnabled", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}
}
