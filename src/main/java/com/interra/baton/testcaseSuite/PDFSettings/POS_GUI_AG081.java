package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG081 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that timecodes in \"SMPTE hh:mm:ss:frame\" are shown in PDF report ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG081");
	}

	public POS_GUI_AG081(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG081.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "POS_GUI_AG081", "copy", null);
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		JSONObject changeMap = new JSONObject();
		changeMap.put("timecode_format", "SMPTE hh:mm:ss:frame");		
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
	
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams" + 
		File.separator + "AVSyncTestStreams"  + File.separator + "Dolby"  + File.separator + "Sync Check 1.ts"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
		
		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			MonitorTask.accessMonitorTask().waitForTaskFinished();
		} catch (Exception e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "POS_GUI_AG081");
		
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
	                    Object startObj = map.get("Start");
	                    Object endObj = map.get("End");
	                    Object durationObj = map.get("Duration");
	                   
	                    if (startObj == null && endObj == null && durationObj == null) {
	                        continue;
	                    }
	                    foundAnyTimecode = true;
	                    boolean startValid = true;
	                    boolean endValid = true;
	                    boolean durationValid = true;

	                    if (startObj != null) {
	                        String start = startObj.toString().trim();
	                        if (!start.isEmpty()) startValid = start.matches(smpteRegex);
	                        TLM.accessTLM().addReport( "[AG081] Verify Start Time format hh:mm:ss:frame", 1, "EQ", startValid ? 1 : 0, 1);
	                    }

	                    if (endObj != null) {
	                        String end = endObj.toString().trim();
	                        if (!end.isEmpty()) endValid = end.matches(smpteRegex);

	                        TLM.accessTLM().addReport( "[AG081] Verify End Time format hh:mm:ss:frame", 1, "EQ", endValid ? 1 : 0, 1);
	                    }

	                    if (durationObj != null) {
	                        String duration = durationObj.toString().trim();
	                        if (!duration.isEmpty()) durationValid = duration.matches(smpteRegex);

	                        TLM.accessTLM().addReport("[AG081] Verify Duration format hh:mm:ss:frame", 1, "EQ", durationValid ? 1 : 0, 1);
	                    }

	                    if (!(startValid && endValid && durationValid)) {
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
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG081", null);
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
