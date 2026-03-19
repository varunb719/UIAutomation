package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG140 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Stream thumbnail on cover page is displayed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG140");
	}

	public POS_GUI_AG140(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG140", 1);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator+"Baton Regression"+ 
		File.separator+"Oliver_Data"+ File.separator+"Data1"+ File.separator+"TestStreams"+ File.separator+"H264Bitstreams"+ File.separator+"2ii"+ File.separator+"football_3000.264";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
		int flag = 0;
		Map<String, Map<String, List<String>>> ImageData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
		for (String image : ImageData.get("coverPage").get("images")) {
			if(image.contains("96_00x00x06x400x06_s.jpg")) {
				flag ++;
				break;
			}
		}
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AG140 ] : Verify that Stream thumbnail on cover page is displayed in PDF reports...",
				1, "EQ",flag , 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG140 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}
}
