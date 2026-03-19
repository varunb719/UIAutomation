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

public class POS_GUI_AG175 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that [Exclude following sections from PDF and XLS reports] works properly for default template <Detailed Report>.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG175");
	}

	public POS_GUI_AG175(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG175", 1);
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Detailed Report", null);
		JSONArray templateList= new JSONArray();
		templateList.put("Detailed Report");
		RestApiCaller.accessRestApiCaller().restoreReportTemplate(templateList);
		
		Object data = RestApiCaller.accessRestApiCaller().GetGivenReportTemplateData("Detailed Report");
		int flag = 0;
		ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = null;
		try {
			rootNode = mapper.readTree(data.toString());
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		Map<String, Boolean> excludeMap = new HashMap<>();
        excludeMap.put("Content Layout", false);
        excludeMap.put("Content Summary", false);
        excludeMap.put("Error Comments", false);
        excludeMap.put("Report Rating", false);
        excludeMap.put("Statistics", false);
        excludeMap.put("Timeline", false);
        excludeMap.put("Video Preview", false);
        excludeMap.put("Flashiness Detail", false);
        excludeMap.put("Scene Change", true);

        System.out.println(excludeMap);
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
		            	TLM.accessTLM().addReport(" [ Settings | POS_GUI_AG175 ] : get_exclude_from_pdf_and_xls has expecetd data ["+sectionName+"] with ["+isExcluded+"] ...", 1, "EQ", 1, 1);
		            }
		            else {
		            	TLM.accessTLM().addReport(" [ Settings | POS_GUI_AG175 ] : get_exclude_from_pdf_and_xls has expecetd data ["+sectionName+"] with ["+isExcluded+"] ...", 1, "EQ", 0, 1);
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
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, List<String>> contentDetails = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(contentDetails);
        
		Map<String, List<String>> expected = getExpectedContentDetails();
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG175 ] : PDF is showing Different items present under [Table of Contents] as per [Detailed Report] ...."
				+ " ...", 1, "EQ", expected.equals(contentDetails)? 1: 0, 1);
    	
    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		String xlsPath = folderPath+File.separator+"EastComm_Sample.mpg.xls";
		Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsPath);
		for (String key : xlsData.keySet()) {
			System.out.println(key);
			if(key.equals("MPEG2 Program") || key.equals("Summary") || key.equals("Compact Report") || key.equals("MPEG2 Video(224)")
					|| key.equals("AC3 Audio(128)") || key.equals("Report Statistics") || key.equals("Error Timeline")) {
				flag ++;
				TLM.accessTLM().addReport(" [ POS_GUI_AG175  ] : XLS data ["+key+"] is present as per [Container Errors Report]  ..... ", 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG175  ] : XLS data is present as per [Detailed Report] ....... ", 1,
				"EQ", flag, 7);
		
	}
	
	
	public static Map<String, List<String>> getExpectedContentDetails() {
		Map<String, List<String>> reportMap = new LinkedHashMap<>();
		reportMap.put("1. Verification Summary", Collections.emptyList());
        reportMap.put("2. Content Summary",
                Arrays.asList("Container", "Video", "Audio"));
        reportMap.put("3. Content Hierarchy", Collections.emptyList());
        reportMap.put("4. Compact Report", Collections.emptyList());
        reportMap.put("5. Error Timeline", Collections.emptyList());
        reportMap.put("6. Report Statistics", Collections.emptyList());
        reportMap.put("7. MPEG2 Program",
                Arrays.asList("Information"));
        reportMap.put("8. MPEG2 Video (ID=224)",
                Arrays.asList("Information", "Conformance Errors", "Video Preview"));
        reportMap.put("9. AC3 Audio (ID=128)",
                Arrays.asList("Information", "Audio Description Errors"));
        reportMap.put("10. SCTE", Collections.emptyList());
        return reportMap;
    }
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG175 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"XMLREPORT");
	}
}
