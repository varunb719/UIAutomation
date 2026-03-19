package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S581 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that on fresh installation, in Default Report Template, after navigating to errors tab,Error Description should be in current columns and Synopsis in Available Columns"
				+"Verify that on fresh installation, in Default Report Template ,after navigating to errors tab, Timecode related columns should be in the current columns (Start Time Code and Duration)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S581, POS_GUI_S582");
	}

	public POS_GUI_S581(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S581", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Baton Default Report", null);
		JSONArray templateList= new JSONArray();
		templateList.put("Baton Default Report");
		RestApiCaller.accessRestApiCaller().restoreReportTemplate(templateList);
		
		Object data = RestApiCaller.accessRestApiCaller().GetGivenReportTemplateData("Baton Default Report");
		int flag = 0;
		ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = null;
		try {
			rootNode = mapper.readTree(data.toString());
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		String[] column = {"Error", "Severity", "Description", "Start TimeCode", "Duration"};
        // Navigate to "message"
        JsonNode messageNode = rootNode.get("message");
        if (messageNode.get("get_configured_template_columns").isArray()) {
            for (JsonNode node : messageNode.get("get_configured_template_columns")) {
            	for (String col : column) {
            		if(col.equals(node.asText())) {
            			flag += 1;
            			break;
            		}
            	}
            }
        }
        TLM.accessTLM().addReport(" [ Settings | POS_GUI_S581 ] : Error Description should be in current columns and Synopsis in Available Columns ...", 1, "EQ", flag == 5 ? 1: 0, 1);
        ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
	    if (contentDetails.get("5. MPEG2 Video (ID=481)__Video Quality Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("5. MPEG2 Video (ID=481)__Video Quality Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	TLM.accessTLM().addReport(
	        				" [ Settings | POS_GUI_S581 ] : Total column is shown [#, Severity, Description, Start, Duration]  ...", 1, "EQ", map.keySet().size() == 5 ? 1: 0, 1);
	            	TLM.accessTLM().addReport(
	        				" [ Settings | POS_GUI_S581 ] : error description should is showing  ...", 1, "EQ", map.keySet().contains("Description") ? 1: 0, 1);
	            	TLM.accessTLM().addReport(
	        				" [ Settings | POS_GUI_S581 ] : synopsis is not showing   ...", 1, "EQ", map.keySet().contains("synopsis") ? 1: 0, 0);
	            }
	        }
	    }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S581 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Test_Template", null);
	}
}
