package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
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

public class POS_GUI_AG171 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that [Exclude following sections from PDF and XLS reports] works properly for default template <Audio Errors Report>.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG171");
	}

	public POS_GUI_AG171(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG171", 1);
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Audio Errors Report", null);
		JSONArray templateList= new JSONArray();
		templateList.put("Audio Errors Report");
		RestApiCaller.accessRestApiCaller().restoreReportTemplate(templateList);
		
		Object data = RestApiCaller.accessRestApiCaller().GetGivenReportTemplateData("Audio Errors Report");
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
		            	TLM.accessTLM().addReport(" [ Settings | POS_GUI_AG171 ] : get_exclude_from_pdf_and_xls has expecetd data ["+sectionName+"] with ["+isExcluded+"] ...", 1, "EQ", 1, 1);
		            }
		            else {
		            	TLM.accessTLM().addReport(" [ Settings | POS_GUI_AG171 ] : get_exclude_from_pdf_and_xls has expecetd data ["+sectionName+"] with ["+isExcluded+"] ...", 1, "EQ", 0, 1);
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
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Audio Errors Report");
		Map<String, List<String>> contentDetails = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(contentDetails);
        
        Map<String, List<String>> expected = getExpectedContentDetails();
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG171 ] : PDF is showingAll the TOC as per [\"Audio Errors Report\"] ...."
				+ " ...", 1, "EQ", expected.equals(contentDetails)? 1: 0, 1);
    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		String xlsPath = folderPath+File.separator+"EastComm_Sample.mpg.xls";
		Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsPath);
		for (String key : xlsData.keySet()) {
			if(key.equals("AC3 Audio(128)")) {
				flag ++;
			}
			for (Integer val : xlsData.get(key).keySet()) {
				if(xlsData.get(key).get(val).contains("Verification Report") || xlsData.get(key).get(val).contains("Content Hierarchy")
					||	xlsData.get(key).get(val).contains("Stream Summary") || xlsData.get(key).get(val).contains("Stream Errors") || xlsData.get(key).get(val).contains("Stream Information")	) {
					flag ++;
					System.out.println(xlsData.get(key).get(val));
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG171  ] : XLS data is present   ..... ", 1,
				"EQ", flag, 6);
		
	}
	
	
	public static Map<String, List<String>> getExpectedContentDetails() {
		Map<String, List<String>> reportMap = new LinkedHashMap<>();
        reportMap.put("1. Verification Summary", Collections.emptyList());
        reportMap.put("2. Content Hierarchy", Collections.emptyList());
        reportMap.put("3. AC3 Audio (ID=128)",
                Arrays.asList(
                        "Information",
                        "Audio Description Errors"
                ));

        return reportMap;
    }
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG171 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"XMLREPORT");
	}
}
