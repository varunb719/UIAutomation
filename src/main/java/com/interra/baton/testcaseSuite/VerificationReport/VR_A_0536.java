package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_A_0536 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if spot check is enabled then the timecode is also displayed in the XML/PDF/XLS/VR report[set segment length] unicode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0536");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0536(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_A_0536", 1);	
		
		String basePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator + "BatonDump"
                + File.separator + "WatchDump"   + File.separator + "watch_1";
		String testFolderPath = basePath;		
		String sourceFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
		        + File.separator + "GXFStreams"  + File.separator + "Cartoon_GXF.gxf";
	
		SuiteUtility.accessSuiteUtility().filecopy(sourceFilePath, testFolderPath);		
		File oldFile = new File(testFolderPath + File.separator + "Cartoon_GXF.gxf");
		File newFile = new File(testFolderPath + File.separator + "こんにちは.mxf");
		testFolderPath = testFolderPath + File.separator + "こんにちは.mxf";
		boolean renameStatus = oldFile.renameTo(newFile);
		System.out.println("Rename success = " + renameStatus);	
		
		Testplan.accessTestplan().importTestplan("VideoQualityChecks.xml");
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().openTestplan("VideoQualityChecks");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(5);
        /* Click on Selective Analysis */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
		
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Spot Checking"), 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Set Segment Length"), 1);
		/** Select hh:mm:ss:ff format from drop down and Pass the value */
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Begin", "10");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Middle", "10");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End", "10");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", testFolderPath);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VideoQualityChecks");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(testFolderPath, "Task", "Detailed Report");
					
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(testFolderPath, "pdf");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(testFolderPath, "xls");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(testFolderPath, "xml");
		
		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		System.out.println(data);
		String SelectiveAnalysisDetails  = data.get("Selective Analysis Details");
		TLM.accessTLM().addReport(" [ VerificationReport | Testcase | VR_B_0021  | 4] :PDF -- schedule with option visible in PDF.",1,
				"EQ",SelectiveAnalysisDetails.equals("Spot check was enabled. Spot Length set as Begin: 00:00:10 (00:00:00:000 - 00:00:10:000), Middle: 00:00:10 (00:00:46:001 - 00:00:56:034), End: 00:00:10 (00:01:32:018 - 00:01:42:068)") ? 1:0, 1);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap
				(FolderName + File.separator + new File(testFolderPath).getName() + ".xls");			
		List<String> keys = Arrays.asList("Selective Analysis Details","Spot check was enabled. Spot Length set as Begin: 00:00:10 (00:00:00:000 - 00:00:10:000), Middle: 00:00:10 (00:00:46:001 - 00:00:56:034), End: 00:00:10 (00:01:32:018 - 00:01:42:068)");	    
	    String excelFileName = new File(testFolderPath).getName() + ".xls";
	    String sheetName = "Summary";

	    boolean xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);
	    TLM.accessTLM().addReport(
	                "Validation VR_A_0536 |2 : " + new File(testFolderPath).getName() + ".  Spot checking  visible in  EXCEL'",
	                1, "EQ",	                xlsResult ? 1 : 0,	                1	        );
	    
	    Document doc = null;
	    String XMLPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(testFolderPath).getName() + ".xml";
	    try {
			doc = XmlUtils.loadXml(XMLPath);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    
	    boolean ScheduledWithXML = XmlUtils.keyExistsInXml(doc, "Spot check was enabled. Spot Length set as Begin: 00:00:10 (00:00:00:000 - 00:00:10:000), Middle: 00:00:10 (00:00:46:001 - 00:00:56:034), End: 00:00:10 (00:01:32:018 - 00:01:42:068)");		
	    TLM.accessTLM().addReport("Validation  | Testcase | VR_A_0536  | 3 ] : XML -- XML should not contains key  'Spo checking'", 1, "EQ", ScheduledWithXML ? 1 : 0,0 );

	    

			
		
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0536 ..... ", 1);
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}
}
