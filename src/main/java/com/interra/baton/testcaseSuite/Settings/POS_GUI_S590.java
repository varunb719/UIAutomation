package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S590 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that for all the templates,Verification Summary is the first section");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S590");
	}

	public POS_GUI_S590(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S590", 1);
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"Material eXchange Format (MXF) Test Plan","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Baton Default Report");
		Browser.getBrowserInstance().delay(2);

		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(mediaFilePath).getName() + ".pdf";
	    TLM.accessTLM().addReport("Testcase | POS_GUI_S590 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    HashMap<String, String>  pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S590 ] : PDF is Start showing [POS_GUI_S590].....", 1, "EQ",pdfData.get("text").startsWith("Verification Report") ? 1 : 0 , 1);
	    
	    RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S590 ] : PDF is Start showing [POS_GUI_S590].....", 1, "EQ",xlsDataMap.get("Compact Report").get(3).get(0).toString().equals("Report Summary") ? 1 : 0 , 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S590 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
