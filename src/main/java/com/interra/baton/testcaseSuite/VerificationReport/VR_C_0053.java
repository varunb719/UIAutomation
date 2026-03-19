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

public class VR_C_0053 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Verification error displays Start and End Timecode in milisec. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0053");
	}

	public VR_C_0053(Browser browser) {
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
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0053.", 1);	
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" +
		                       File.separator + "MOV" + File.separator + "Magnasys" +File.separator + "446440-10170500_10180500-SUBTITLE_TOO_LOW.mov";		
	
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_C_0053", "copy", null);
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		JSONObject changeMap = new JSONObject();
	    changeMap.put("timecode_format", "hh:mm:ss:msec");
	    RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_C_0053", changeMap);	
	
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("446440-10170500_10180500-SUBTITLE_TOO_LOW.mov");	
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0053");
		HashMap<String,HashMap<String,HashMap<String,String>>> mymap=VerificationReport.accessVerificationReport().getAllErrors();
			
		System.out.println(mymap);
		boolean validPairFound = false;
		/* ---------- Millisecond timecode validation ---------- */
		boolean validMsecPairFound = false;
		String msecRegex = "^\\d{2}:\\d{2}:\\d{2}:\\d{3}$";

		for (HashMap<String, HashMap<String, String>> stream : mymap.values()) {

		    for (HashMap<String, String> errorDetails : stream.values()) {

		        String start = errorDetails.get("selectedStartTimeCode");
		        String end   = errorDetails.get("selectedEndTimeCode");

		        // Manual TC requirement → BOTH must exist and be in msec format
		        if (start != null && !start.isEmpty() &&
		            end   != null && !end.isEmpty() &&
		            start.matches(msecRegex) &&
		            end.matches(msecRegex)) {

		            validMsecPairFound = true;
		            break;
		        }
		    }

		    if (validMsecPairFound) break;
		}

		/* ---------- Final assertion ---------- */
		TLM.accessTLM().addReport(
		        "[VR_C_0053] Verify Start & End timecodes are displayed in milliseconds format",
		        1,
		        "EQ",
		        validMsecPairFound ? 1 : 0,
		        1
		);


	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0053", null);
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
