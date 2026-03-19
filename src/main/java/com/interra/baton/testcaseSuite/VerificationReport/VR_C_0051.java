package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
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

public class VR_C_0051 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Verification error display Start and End SMPTE timecode for unicode stream.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_C_0051");
	}

	public VR_C_0051(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0051.", 1);
		String basePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
                + File.separator + "BatonDump"   + File.separator + "WatchDump" + File.separator + "watch_1";
		String testFolderPath = basePath + File.separator + "テスト";		
		File testFolder = new File(testFolderPath);
		if (!testFolder.exists()) {
		    testFolder.mkdirs();
		    System.out.println("Created folder: " + testFolderPath);
		}		
		String sourceFilePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+ "BatonDump"
		                       + File.separator + "TestStreams" + File.separator + "MXF" + File.separator + "10 minutes.mxf";		
		SuiteUtility.accessSuiteUtility().filecopy(sourceFilePath, testFolderPath);
		File oldFile = new File(testFolderPath + File.separator + "10 minutes.mxf");
		File newFile = new File(testFolderPath + File.separator + "こんにちは.mxf");
		
		boolean renameStatus = oldFile.renameTo(newFile);
		System.out.println("Rename success = " + renameStatus);			
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_C_0051", "copy", null);
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		JSONObject changeMap = new JSONObject();
		changeMap.put("timecode_format", "SMPTE hh:mm:ss:frame");		
		RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_C_0051", changeMap);
		
		String Path = newFile.getAbsolutePath();
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("こんにちは.mxf");	
	    VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0051");
		HashMap<String,HashMap<String,HashMap<String,String>>> mymap=VerificationReport.accessVerificationReport().getAllErrors();
		/* ---------- SMPTE validation ---------- */
		boolean validPairFound = false;
		String smpteRegex = "^\\d{2}:\\d{2}:\\d{2}:\\d{2}$";
		for (HashMap<String, HashMap<String, String>> stream : mymap.values()) {
		    for (HashMap<String, String> errorDetails : stream.values()) {
		        String start = errorDetails.get("selectedStartTimeCode");
		        String end   = errorDetails.get("selectedEndTimeCode");
		        if (start != null && !start.isEmpty() &&
		            end   != null && !end.isEmpty()) {
		            if (start.matches(smpteRegex) && end.matches(smpteRegex)) {
		                validPairFound = true;
		                break;
		            }
		        }
		    }
		    if (validPairFound) break;
		}

		TLM.accessTLM().addReport("[VR_C_0051] Verify Start & End timecodes are in SMPTE format",   1, "EQ", validPairFound ? 1 : 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0051", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
