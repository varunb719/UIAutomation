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

public class VR_C_0054 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Verification error displays Start and End Frame Index.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0054");
	}

	public VR_C_0054(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0054.", 1);	
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" +
		                       File.separator + "MOV" + File.separator + "Magnasys" +File.separator + "446440-10170500_10180500-SUBTITLE_TOO_LOW.mov";		
	
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_C_0054", "copy", null);
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		JSONObject changeMap = new JSONObject();
	    changeMap.put("timecode_format", "Frame Index");
	    RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_C_0054", changeMap);	
	
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("446440-10170500_10180500-SUBTITLE_TOO_LOW.mov");	
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0054");
		HashMap<String,HashMap<String,HashMap<String,String>>> mymap=VerificationReport.accessVerificationReport().getAllErrors();			
		System.out.println(mymap);
		
		boolean validPairFound = false;
		String frameIndexRegex = "^\\d+$";

		for (Map.Entry<String, HashMap<String, HashMap<String, String>>> streamEntry : mymap.entrySet()) {

		    String streamName = streamEntry.getKey();
		    HashMap<String, HashMap<String, String>> stream = streamEntry.getValue();

		    for (Map.Entry<String, HashMap<String, String>> errorEntry : stream.entrySet()) {

		        String errorId = errorEntry.getKey();
		        HashMap<String, String> errorDetails = errorEntry.getValue();

		        String start = errorDetails.get("selectedStartTimeCode");
		        String end   = errorDetails.get("selectedEndTimeCode");

		        // ---- Debug print for every error ----
		        System.out.println(
		            "[DEBUG] Stream=" + streamName +
		            " | ErrorID=" + errorId +
		            " | Start=" + start +
		            " | End=" + end
		        );

		        boolean startValid = start != null && !start.isEmpty() && start.matches(frameIndexRegex);
		        boolean endValid   = end   != null && !end.isEmpty()   && end.matches(frameIndexRegex);

		        // ---- Log exact failure reason ----
		        if (!startValid || !endValid) {
		            TLM.accessTLM().addReport(
		                "[VR_C_0054][FAIL-DETAIL] Stream=" + streamName +
		                " ErrorID=" + errorId +
		                " Start=" + start +
		                " End=" + end,
		                1, "EQ", 0, 1
		            );
		        }

		        if (startValid && endValid) {
		            validPairFound = true;

		            TLM.accessTLM().addReport(
		                "[VR_C_0054][PASS-DETAIL] Valid Frame Index pair found at ErrorID=" + errorId,
		                1, "EQ", 1, 1
		            );

		            break;
		        }
		    }

		    if (validPairFound) break;
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0054", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
