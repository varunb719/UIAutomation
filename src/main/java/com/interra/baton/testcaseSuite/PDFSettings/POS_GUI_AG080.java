package com.interra.baton.testcaseSuite.PDFSettings;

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
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG080 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private final void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO", "Verify that timecodes in hh:mm:ss:msec are shown in PDF report.");
        attributeMap.put("JIRA_ID", "NONE");
        attributeMap.put("PRIORITY", "1");
        attributeMap.put("TESTCASE_ID", "POS_GUI_AG080");
    }

    public POS_GUI_AG080(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase
     ************************/
    public final void executeTestcase() throws XmlRpcException {

        objBrowser.objTLM.addReport(
                "[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG080.", 1);

        String folderName =
                SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderName);

        // Copy template & import testplan
        RestApiCaller.accessRestApiCaller()
                .actionOnReportTemplate("Detailed Report", "POS_GUI_AG080", "copy", null);

        Testplan.accessTestplan()
                .importTestplan("All_LogsAndChecksEnabled_Testplan.xml");

        // Set timecode format = hh:mm:ss:msec
        JSONObject changeMap = new JSONObject();
        changeMap.put("timecode_format", "hh:mm:ss:msec");
        RestApiCaller.accessRestApiCaller()
                .updateReportTemplate("Copy_Template", changeMap);

        // Use correct MXF stream as per manual testcase
        String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
                + File.separator + "MP4Streams"
                + File.separator + "Shakira.mp4";

        HashMap<String, String> taskMap = new HashMap<>();
        taskMap.put("media_file", path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");

        RestApiCaller.accessRestApiCaller()
                .createTask("", "Create a Task", taskMap, null);

        MonitorTask.accessMonitorTask().waitForTaskFinished();

        File rmlFile =
                RestApiCaller.accessRestApiCaller().getRMLPath(path, "Task", "POS_GUI_AG080");

        Map<String, Object> contentDetails =
                RMLParser.accessRMLParser().getHeaderChildren(rmlFile, "Content Details");

        System.out.println(contentDetails);
        String timecodeRegex = "\\d{2}:\\d{2}:\\d{2}:\\d{3}";

        String[] errorKeys = {
                "8. Container - MP4 File__MP4 File Errors",
                "9. MPEG4 Video (ID=1)__Video Quality Errors",
                "10. AAC Audio (ID=2)__Audio Quality Errors"
        };

        

        boolean validationStatus = true;
        boolean foundAnyError = false;

        for (String key : errorKeys) {

            Object sectionObj = contentDetails.get(key);

            if (sectionObj instanceof ArrayList<?> errorList && !errorList.isEmpty()) {

                foundAnyError = true;

                for (Object item : errorList) {

                    if (item instanceof Map<?, ?> map) {

                        String start = String.valueOf(map.get("Start")).trim();
                        String end = String.valueOf(map.get("End")).trim();
                        String duration = String.valueOf(map.get("Duration")).trim();

                        
                        boolean startValid = start.isEmpty() || start.matches(timecodeRegex);
                        boolean endValid = end.isEmpty() || end.matches(timecodeRegex);
                        boolean durationValid = duration.isEmpty() || duration.matches(timecodeRegex);

                        if (!(startValid && endValid && durationValid)) {
                            validationStatus = false;
                        }
                    }
                }
            }
        }

        if (!foundAnyError) {
            TLM.accessTLM().addReport(
                    "[AG080] No errors found in report → validation cannot be performed",
                    1, "EQ", 0, 1);
        } else {
            TLM.accessTLM().addReport(
                    "[AG080] Verify all timecodes are in hh:mm:ss:msec format",
                    1, "EQ", validationStatus ? 1 : 0, 1);
        }



        // ==============================================

        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderName);
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {

        objBrowser.objTLM.addReport(
                "[ MESS | cleanState ] : Execution initiated for POS_GUI_AG080 ..... ",
                1);
        try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG080", null);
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
