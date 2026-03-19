package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0073 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton reports the duration of any quality error in SMPTE hh:mm:ss:frame in XLS report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0073");
	}

	public VR_C_0073(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0073.", 1);	
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "StreamsForQualityChecks" +
		                       File.separator + "InternallyGenerated" + File.separator + "AudioQualityChecks" +File.separator + "Audio Clipping" 
				+File.separator + "Yeh Mera Dil.mp3";		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "VR_C_0073", "copy", null);
		Testplan.accessTestplan().importTestplan("AudioQualityChecks.xml");
		JSONObject changeMap = new JSONObject();
		changeMap.put("timecode_format", "SMPTE hh:mm:ss:frame");
	    RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_C_0073", changeMap);	
	
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AudioQualityChecks");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "xls");	
		String xmlFolder = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		String excelPath = xmlFolder + File.separator + new File(Path).getName() + ".xls";
		Map<String, Map<Integer, List<Object>>> xlsDataMap =
		        SuiteUtility.accessSuiteUtility().readExcelAsMap(excelPath);
		boolean xlsDurationFound = false;
		boolean xlsDurationValid = true;

		for (Map.Entry<String, Map<Integer, List<Object>>> sheetEntry : xlsDataMap.entrySet()) {
		    String sheetName = sheetEntry.getKey();
		    Map<Integer, List<Object>> sheetData = sheetEntry.getValue();
		    for (List<Object> row : sheetData.values()) {
		        for (Object cell : row) {
		            if (cell == null) continue;
		            String value = cell.toString().trim();		          
		            if (value.matches("\\d{2}:\\d{2}:\\d{2}:\\d{2}")) {
		                xlsDurationFound = true;
		                if (!value.matches("^\\d{2}:\\d{2}:\\d{2}:\\d{2}$")) {
		                    xlsDurationValid = false;
		                }
		            }
		        }
		    }
		}

		/* ---------- Reporting ---------- */

		if (!xlsDurationFound) {
		    TLM.accessTLM().addReport(
		        "[VR_C_0072 | XLS] No SMPTE duration values found in XLS → validation failed",  1, "EQ", 0, 1);
		} else {
		    TLM.accessTLM().addReport(
		        "[VR_C_0072 | XLS] Verify Duration in XLS is SMPTE hh:mm:ss:frame",  1, "EQ", xlsDurationValid ? 1 : 0, 1);
		}


	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("AudioQualityChecks", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0073", null);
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
