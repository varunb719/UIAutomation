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

public class VR_C_0072 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","VR_C_72	Verify that Baton reports the duration of any quality error in SMPTE hh:mm:ss:frame in PDF report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_C_0072");
	}

	public VR_C_0072(Browser browser) {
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
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0072.", 1);	
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "StreamsForQualityChecks" +
		                       File.separator + "InternallyGenerated" + File.separator + "AudioQualityChecks" +File.separator + "Audio Clipping" 
				+File.separator + "Yeh Mera Dil.mp3";		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "VR_C_0072", "copy", null);
		Testplan.accessTestplan().importTestplan("AudioQualityChecks.xml");
		JSONObject changeMap = new JSONObject();
		changeMap.put("timecode_format", "SMPTE hh:mm:ss:frame");
	    RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_C_0072", changeMap);	
	
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AudioQualityChecks");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Yeh Mera Dil.mp3");	
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0072");
		HashMap<String,HashMap<String,HashMap<String,String>>> mymap=VerificationReport.accessVerificationReport().getAllErrors();			
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "VR_C_0072");		
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println("Cover Page Data : ");
	    System.out.println(contentDetails);
	    String smpteRegex = "^\\d{2}:\\d{2}:\\d{2}:\\d{2}$";
	    boolean validationStatus = true;
	    boolean foundAnyTimecode = false;
	    for (Map.Entry<String, Object> entry : contentDetails.entrySet()) {
	        Object sectionObj = entry.getValue();
	        if (sectionObj instanceof ArrayList<?> errorList && !errorList.isEmpty()) {
	            for (Object item : errorList) {
	            	if (item instanceof Map<?, ?> map) {
	                   
	                    Object durationObj = map.get("Duration");
	                   
	                    if ( durationObj == null) {
	                        continue;
	                    }
	                    foundAnyTimecode = true;	                  
	                    boolean durationValid = true;
	                  
	                    if (durationObj != null) {
	                        String duration = durationObj.toString().trim();
	                        if (!duration.isEmpty()) durationValid = duration.matches(smpteRegex);

	                        TLM.accessTLM().addReport("[AG081] Verify Duration format hh:mm:ss:frame", 1, "EQ", durationValid ? 1 : 0, 1);
	                    }

	                    if (!( durationValid)) {
	                        validationStatus = false;
	                    }
	                }
	            }
	        }
	    }

	    if (!foundAnyTimecode) {
	        TLM.accessTLM().addReport( "[AG081] No timecode fields found in error sections → validation cannot be performed",
	                1, "EQ", 0, 1);
	    } else {
	        TLM.accessTLM().addReport( "[AG081] Verify all timecodes are in SMPTE hh:mm:ss:frame format", 1, "EQ", validationStatus ? 1 : 0, 1);
	    }

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);


	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("AudioQualityChecks", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0072", null);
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
