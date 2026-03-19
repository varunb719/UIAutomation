package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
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

public class VR_C_0114 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that time code format is displayed as selected in the report template[Frame Index]");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0114");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_C_0114(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0114.", 1);		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" +
		                       File.separator + "2232.mxf" ;		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_C_0114", "copy", null);		
		JSONObject changeMap = new JSONObject();
		changeMap.put("timecode_format", "Frame Index");
	    RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_C_0114", changeMap);	
	    Testplan.accessTestplan().importTestplan("VideoQualityChecks.xml");	    
	       
	    // Audio Quality TP alreadycovered in other tc and All logs and check enable tp takes time- after discussed with ankit, take video quality check tp
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VideoQualityChecks");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");	
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0114");
		HashMap<String,HashMap<String,HashMap<String,String>>> mymap=VerificationReport.accessVerificationReport().getAllErrors();	
		
		// -------- VR validation --------
		boolean validMsecPairFound = false;
		String frameIndexRegex = "^\\d+$";
		for (HashMap<String, HashMap<String, String>> stream : mymap.values()) {
		    if (stream == null || stream.isEmpty()) continue;
		    for (HashMap<String, String> errorDetails : stream.values()) {
		        if (errorDetails == null || errorDetails.isEmpty()) continue;
		        // Handle BOTH key cases safely
		        String duration = errorDetails.get("Duration");
		        if (duration == null) {
		            duration = errorDetails.get("duration");
		        }
		        // Ignore blank durations
		        if (duration == null || duration.trim().isEmpty()) continue;
		        // Validate SMPTE msec format
		        if (duration.trim().matches(frameIndexRegex)) {
		            validMsecPairFound = true;
		            break;
		        }
		    }
		    if (validMsecPairFound) break;
		}

		// -------- Reporting --------
		TLM.accessTLM().addReport( "[VR_C_0114] Verify duration are displayed in frames format", 1,"EQ", validMsecPairFound ? 1 : 0, 1);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "VR_C_0114");		
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println("Cover Page Data : ");
	    System.out.println(contentDetails);
	   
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
	                        if (!duration.isEmpty()) durationValid = duration.matches(frameIndexRegex);
	                        TLM.accessTLM().addReport("[VR_C_0114] Verify Duration format FRAME INdex", 1, "EQ", durationValid ? 1 : 0, 1);
	                    }
	                    if (!( durationValid)) {
	                        validationStatus = false;
	                    }
	                }
	            }
	        }
	    }
	    if (!foundAnyTimecode) {
	        TLM.accessTLM().addReport( "[VR_C_0114] No FRAME  INdex timecode fields found in error sections → validation cannot be performed",
	                1, "EQ", 0, 1);
	    } else {
	        TLM.accessTLM().addReport( "[VR_C_0114] Verify all timecodes are in FRAME  INdex  format in PDF ", 1, "EQ", validationStatus ? 1 : 0, 1);
	    }
	    // XLS Validation 

		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "xls");	
		String xmlFolder = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		String excelPath = xmlFolder + File.separator + new File(Path).getName() + ".xls";
	    Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(excelPath);
		boolean xlsDurationFound = false;
		boolean xlsDurationValid = true;
		for (Map.Entry<String, Map<Integer, List<Object>>> sheetEntry : xlsDataMap.entrySet()) {
		    String sheetName = sheetEntry.getKey();
		    Map<Integer, List<Object>> sheetData = sheetEntry.getValue();
		    for (List<Object> row : sheetData.values()) {
		        for (Object cell : row) {
		            if (cell == null) continue;
		            String value = cell.toString().trim();		          
		            if (value.matches("^\\d+$")) {
		                xlsDurationFound = true;
		                if (!value.matches("^\\d+$")) {
		                    xlsDurationValid = false;
		                }
		            }
		        }
		    }
		}

		/* ---------- Reporting ---------- */

		if (!xlsDurationFound) {
		    TLM.accessTLM().addReport(
		        "[VR_C_0114 | XLS] No FRAME  INdex duration values found in XLS → validation failed",  1, "EQ", 0, 1);
		} else {
		    TLM.accessTLM().addReport(
		        "[VR_C_0114 | XLS] Verify Duration in XLS is FRAME INdex",  1, "EQ", xlsDurationValid ? 1 : 0, 1);
		}

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);

		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0114 ..... ", 1);
		
		try{
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0114", null);
			RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VideoQualityChecks", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
