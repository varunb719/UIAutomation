package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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

public class POS_GUI_AG172 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that [Exclude following sections from PDF and XLS reports] works properly for default template <Audio Errors Report>.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG172");
	}

	public POS_GUI_AG172(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG172", 1);
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Baton Compact Report", null);
		JSONArray templateList= new JSONArray();
		templateList.put("Baton Compact Report");
		RestApiCaller.accessRestApiCaller().restoreReportTemplate(templateList);
		
		Object data = RestApiCaller.accessRestApiCaller().GetGivenReportTemplateData("Baton Compact Report");
		int flag = 0;
		ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = null;
		try {
			rootNode = mapper.readTree(data.toString());
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		Map<String, Boolean> excludeMap = new HashMap<>();
        excludeMap.put("Content Layout", true);
        excludeMap.put("Content Summary", true);
        excludeMap.put("Error Comments", false);
        excludeMap.put("Report Rating", true);
        excludeMap.put("Statistics", true);
        excludeMap.put("Timeline", true);
        excludeMap.put("Video Preview", true);
        excludeMap.put("Flashiness Detail", true);
        excludeMap.put("Scene Change", true);

		JsonNode messageNode = rootNode.get("message");
		if (messageNode != null && messageNode.has("get_exclude_from_pdf_and_xls")) {
		    JsonNode excludeNode = messageNode.get("get_exclude_from_pdf_and_xls");
		    if (excludeNode.isObject()) {
		        Iterator<Map.Entry<String, JsonNode>> fields = excludeNode.fields();
		        while (fields.hasNext()) {
		            Map.Entry<String, JsonNode> entry = fields.next();

		            String sectionName = entry.getKey();
		            boolean isExcluded = entry.getValue().asBoolean();
		            if(excludeMap.containsKey(sectionName) && excludeMap.get(sectionName).equals(isExcluded)) {
		            	TLM.accessTLM().addReport(" [ Settings | POS_GUI_AG172 ] : get_exclude_from_pdf_and_xls has expecetd data ["+sectionName+"] with ["+isExcluded+"] ...", 1, "EQ", 1, 1);
		            }
		            else {
		            	TLM.accessTLM().addReport(" [ Settings | POS_GUI_AG172 ] : get_exclude_from_pdf_and_xls has expecetd data ["+sectionName+"] with ["+isExcluded+"] ...", 1, "EQ", 0, 1);
		            }
		            
		        }
		    }
		}

		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MPEG2PSStreams"+File.separator+"EastComm"+
				File.separator+"EastComm_Sample.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Compact Report");
		Map<String, List<String>> contentDetails = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		Map<String, String> coverPageData = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : cover Page Data is not available with compact PDF reports...",
				1, "EQ",coverPageData.size() , 0);
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG172 ] : PDF is showing Different items present under [Table of Contents] as per [Baton Compact Report] ........"
				+ " ...", 1, "EQ", contentDetails.size() , 0);
    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		String xlsPath = folderPath+File.separator+"EastComm_Sample.mpg.xls";
		Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsPath);
		for (String key : xlsData.keySet()) {
			if(key.equals("Compact Report")) {
				flag ++;
			}
			for (Integer val : xlsData.get(key).keySet()) {
				if(xlsData.get(key).get(val).contains("Report Summary")) {
					flag ++;
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG172  ] : XLS data is present as per [Baton Compact Report] ..... ", 1,
				"EQ", flag, 2);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG172 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"XMLREPORT");
	}
}
