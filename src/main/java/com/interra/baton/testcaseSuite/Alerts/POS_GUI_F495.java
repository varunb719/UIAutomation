package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F495 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify PDF reports for profiled tasks with language provided in Report template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F495");
	}

	public POS_GUI_F495(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F495", 1);
		
		String spanishWord = "Informe compacto";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "Copy_Template", "copy", null);
		JSONObject changeMap = new JSONObject();
		changeMap.put("report_language" , "Spanish");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/Astral/C2614501.gxf";
		RestApiCaller.accessRestApiCaller().createProfiles(Path, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Copy_Template");
		
		RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(Path, "pdf");
		RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(Path, "xls");
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName+File.separator+"C2614501.gxf.xls");
		System.out.println(xlsDataMap.keySet());
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_F495 ] : PDF is created with spanish language....",
				1, "EQ", xlsDataMap.keySet().contains(spanishWord) ? 1 : 0, 1);
		
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(FolderName+File.separator+"C2614501.gxf.pdf");
		System.out.println(pdfData.get("text").contains(spanishWord));
		
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_F495 ] : PDF is created with spanish language....",
				1, "EQ", pdfData.get("text").contains(spanishWord) ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F495 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
	}
}
