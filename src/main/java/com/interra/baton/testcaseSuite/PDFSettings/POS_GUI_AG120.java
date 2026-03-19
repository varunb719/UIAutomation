package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG120 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that all fields should be shown properly in Verification Summary.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG120");
	}

	public POS_GUI_AG120(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG120", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"GXFStreams"+File.separator+"Profile.gxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Testplan!@#$%^&");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		String [] Arr = {"Content Verified", "Checker", "Test Plan Used", "Status",
				 "Format", "Progress", "Task Result", "QC Duration", "Number of errors",
				 "Allocated Cores", "Number of warnings", "BATON Version", "Number of info",
				 "Platform", "Task Created on", "Task Id", "Priority", "Scheduled with"};
        Map<String, String> VerificationSummaryData = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        for(String check_key : Arr) {
        	TLM.accessTLM().addReport(
    				" [ ALERTS | POS_GUI_AG120 ] : Verifcation summary ["+check_key+"] fields is showing ...",
    				1, "EQ",VerificationSummaryData.keySet().contains(check_key)? 1: 0 , 1);
        }
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG120 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}
}
