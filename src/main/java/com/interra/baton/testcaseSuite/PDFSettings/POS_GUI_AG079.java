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

public class POS_GUI_AG079 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that timecodes in \"Frame Index\" are shown in PDF report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG079");
	}

	public POS_GUI_AG079(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG079.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "POS_GUI_AG079", "copy", null);
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		JSONObject changeMap = new JSONObject();
		changeMap.put("timecode_format", "Frame Index");		
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" + 
		File.separator + "Shakira.mp4"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			MonitorTask.accessMonitorTask().waitForTaskFinished();
		} catch (Exception e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "POS_GUI_AG079");
		
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println("Cover Page Data : ");
	    System.out.println(contentDetails);
	    String frameIndexRegex = "^\\d+$";
	    boolean validationStatus = true;
	    boolean foundAnyError = false;
	    

	    String[] errorKeys = {
	            "8. Container - MP4 File__MP4 File Errors",
	            "9. MPEG4 Video (ID=1)__Video Quality Errors",
	            "10. AAC Audio (ID=2)__Audio Quality Errors"
	    };

	    for (String key : errorKeys) {
	        Object sectionObj = contentDetails.get(key);
	        if (sectionObj instanceof ArrayList<?> errorList && !errorList.isEmpty()) {
	            foundAnyError = true;
	            for (Object item : errorList) {

	                if (item instanceof Map<?, ?> map) {

	                    String start = String.valueOf(map.get("Start")).trim();
	                    String end = String.valueOf(map.get("End")).trim();
	                    String duration = String.valueOf(map.get("Duration")).trim();

	                    boolean startValid = start.isEmpty() || start.matches(frameIndexRegex);
	                    boolean endValid = end.isEmpty() || end.matches(frameIndexRegex);
	                    boolean durationValid = duration.isEmpty() || duration.matches(frameIndexRegex);

	                    TLM.accessTLM().addReport("[AG079] Verify Start Time is Frame Index", 1, "EQ", startValid ? 1 : 0, 1);
	                    TLM.accessTLM().addReport("[AG079] Verify End Time is Frame Index", 1, "EQ", endValid ? 1 : 0, 1);
	                    TLM.accessTLM().addReport("[AG079] Verify Duration is Frame Index", 1, "EQ", durationValid ? 1 : 0, 1);

	                    if (!(startValid && endValid && durationValid)) {
	                        validationStatus = false;
	                    }
	                }
	            }
	        }
	    }

	    if (!foundAnyError) {
	       
	        TLM.accessTLM().addReport( "[AG079] No error entries found → validation cannot be performed",
	                1, "EQ", 0, 1);
	    }
	    else {
	        
	        TLM.accessTLM().addReport( "[AG079] Duration,Start Time,End Time for errors should be shown in following format: Frame Index format",
	                1, "EQ", validationStatus ? 1 : 0, 1);
	    }

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG079", null);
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
