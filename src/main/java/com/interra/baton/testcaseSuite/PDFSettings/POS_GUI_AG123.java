package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG123 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Content Summary,Content Hierarcy,Compact Report , Content Layout,Error Timeline , Report Statistics should be dumped properly in PDF for package formats.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG123");
	}

	public POS_GUI_AG123(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG123", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"batonDump"+File.separator+"TestPlan"+File.separator+"ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+File.separator+"Baton Regression"+File.separator+"BatonQA"+File.separator+"StreamsforPriorityRegression"+File.separator+"PackageFormat"+File.separator+"v5.0.2_streams"+
		File.separator+"Nested_HLS"+File.separator+"CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p"+File.separator+"CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p.m3u8";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		String [] Arr = {"1. Verification Summary", "2. Content Summary", "3. Content Hierarchy", "4. Compact Report", "5. Error Timeline", "6. Report Statistics", "7. HTTP Live Streaming"};
        Map<String, List<String>> tableOfContentData = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
        System.out.println(tableOfContentData.keySet());
        for(String check_key : Arr) {
        	TLM.accessTLM().addReport(
    				" [ ALERTS | POS_GUI_AG123 ] : Verifcation summary ["+check_key+"] fields is showing ...",
    				1, "EQ",tableOfContentData.keySet().contains(check_key)? 1: 0 , 1);
        }
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG123 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}
}
