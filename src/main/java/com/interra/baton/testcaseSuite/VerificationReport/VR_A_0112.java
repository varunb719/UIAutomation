package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0112 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the Start and End columns are also displayed in the PDF report."
				+ "Verify that the Start and End columns are also displayed in the XLS report"
				+ "Verify that Baton display the timecode in the PDF report if the timecode Format is SMPTE hh:mm:ss:frame");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0112,VR_A_0113,VR_A_0028");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0112(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0112,VR_A_0113,VR_A_0028.", 1);
// REST - Saurabh is doing discussion on this api- so import using 
		//RestApiCaller.accessRestApiCaller().importReportTemplate("TestPDF_ReportTemplate", true);
		
		ReportTemplates.accessReportTemplates().ImportReportTemplate("TestPDF_ReportTemplate", true);
		
		Testplan.accessTestplan().importTestplan("VideoQualityChecks.xml");
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MXFStreams"+ File.separator+"10 minutes.mxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VideoQualityChecks");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","TestPDF_ReportTemplate");
		
		System.out.println(rml_filename.getAbsolutePath());
               
        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        
        List<String> keys = Arrays.asList("Start", "End");

        // VR_A_112
        boolean result = RMLParser.accessRMLParser().validateKeysInSection(contentDetails, "_Video Quality Errors",keys);
        
        TLM.accessTLM().addReport("Validation VR_A_112: PDF sheet contains required columns 'Start' and 'End'", 1, "EQ", result ? 1 : 0, 1);

        //VR_A_113
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName+File.separator+"10 minutes.mxf.xls");
		System.out.println(xlsDataMap.keySet());

		
		List<String> columnsToCheck = Arrays.asList("Start", "End");

		Map<Integer, List<Object>> sheetData = xlsDataMap.get("MPEG2 Video(2)(2)");

		boolean excelResult = validateKeysInSheet(sheetData, columnsToCheck, "MPEG2 Video(2)(2)");
		TLM.accessTLM().addReport("Validation VR_A_113: Excel sheet contains required columns 'Start' and 'End'", 1, "EQ", excelResult ? 1 : 0, 1);

		
		//VR_A_28
	     // Format: hh:mm:ss:ff
	     String timecodeFormat = "^\\d{2}:\\d{2}:\\d{2}:\\d{2}$";
	
	     // Validate for VIDEO QUALITY ERRORS
	     boolean videoResult = RMLParser.accessRMLParser().validateKeysWithFormat(
	             contentDetails,
	             "_Video Quality Errors",
	             keys,
	             timecodeFormat
	     );
	     TLM.accessTLM().addReport(
	             "Validation VR_A_0028 : Video Start/End columns exist and follow SMPTE format",
	             1, "EQ",
	             videoResult ? 1 : 0,
	             1
	     );


        
        
        
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0112,VR_A_0113,VR_A_0028 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VideoQualityChecks", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			
				} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public boolean validateKeysInSheet(Map<Integer, List<Object>> sheetData, List<String> keysToFind, String sheetName) {
	    boolean overallStatus = true;
	    try {
	        Map<String, Boolean> foundMap = new HashMap<>();
	        for (String key : keysToFind) { foundMap.put(key, false); }

	        for (Map.Entry<Integer, List<Object>> rowEntry : sheetData.entrySet()) {
	            List<Object> row = rowEntry.getValue();
	            for (Object cellObj : row) {
	                if (cellObj == null) continue;
	                String cell = cellObj.toString().trim();
	                for (String key : keysToFind) {
	                    if (!foundMap.get(key) && cell.equalsIgnoreCase(key)) { foundMap.put(key, true); }
	                }
	            }
	        }

	        for (String key : keysToFind) {
	            boolean exists = foundMap.get(key);
	            TLM.accessTLM().addReport("Validation: Key '" + key + "' exists in sheet '" + sheetName + "'", 1, "EQ", exists ? 1 : 0, 1);
	            if (!exists) { overallStatus = false; }
	        }

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("[ERROR] validateKeysInSheet(): " + e.getMessage(), 1);
	        return false;
	    }
	    return overallStatus;
	}

	
	public boolean validateExcelHeaderColumns(
	        Map<String, Map<Integer, List<Object>>> excelData,
	        String sheetName,
	        List<String> requiredColumns
	) {
	    boolean overallStatus = true;

	    try {
	        Map<Integer, List<Object>> sheet = excelData.get(sheetName);

	        if (sheet == null) {
	            TLM.accessTLM().addReport("[ERROR] Sheet not found: " + sheetName, 1);
	            return false;
	        }

	        List<Object> headerRow = null;

	        // -------------------------
	        // 🔍 AUTO-DETECT HEADER ROW
	        // -------------------------
	        for (Map.Entry<Integer, List<Object>> entry : sheet.entrySet()) {
	            List<Object> row = entry.getValue();
	            if (row == null) continue;

	            for (Object cell : row) {
	                if (cell != null && requiredColumns.contains(cell.toString().trim())) {
	                    headerRow = row;
	                    break;
	                }
	            }
	            if (headerRow != null) break;
	        }

	        if (headerRow == null) {
	            TLM.accessTLM().addReport(
	                "[ERROR] Could not locate header row in sheet: " + sheetName,
	                1
	            );
	            return false;
	        }

	        // Convert header row to text list
	        List<String> headerText = new ArrayList<>();
	        for (Object cell : headerRow) {
	            headerText.add(cell == null ? "" : cell.toString().trim());
	        }

	        // -------------------------
	        // 🔍 VALIDATE EACH COLUMN
	        // -------------------------
	        for (String col : requiredColumns) {
	            boolean exists = headerText.contains(col);

	            TLM.accessTLM().addReport(
	                "Validation: Sheet [" + sheetName + "] must contain column '" + col + "'",
	                1, "EQ",
	                exists ? 1 : 0,
	                1
	            );

	            if (!exists) overallStatus = false;
	        }

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("[ERROR] validateExcelHeaderColumns(): " + e.getMessage(), 1);
	        return false;
	    }

	    return overallStatus;
	}

}
