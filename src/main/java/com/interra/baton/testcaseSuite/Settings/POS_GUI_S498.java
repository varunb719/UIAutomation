package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S498 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that locale change takes place properly in PDF and XLS report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S498, POS_GUI_AG115");
	}

	public POS_GUI_S498(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S498", 1);
		
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "Copy_Template", "copy", null);
		JSONObject changeMap = new JSONObject();
		changeMap.put("report_language" , "Spanish");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		String spanishWord = "Informe compacto";
		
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
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Copy_Template");
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "xls");
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName+File.separator+"CSM_MultitaskingKids.mpg.xls");
		System.out.println(xlsDataMap.keySet());
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_S498 ] : XLS is created with spanish language....",
				1, "EQ", xlsDataMap.keySet().contains(spanishWord) ? 1 : 0, 1);
		
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(FolderName+File.separator+"CSM_MultitaskingKids.mpg.pdf");
		System.out.println(pdfData.get("text").contains(spanishWord));
		
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_S498 ] : PDF is created with spanish language....",
				1, "EQ", pdfData.get("text").contains(spanishWord) ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S498 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		//clear folder
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
		JSONObject changeMap = new JSONObject();
		changeMap.put("report_language" , "English");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
	}
}
