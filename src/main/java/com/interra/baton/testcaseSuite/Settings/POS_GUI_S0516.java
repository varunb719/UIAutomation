package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class POS_GUI_S0516 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	static int commaValidator = 0;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the EBU codes are displayed correctly in the PDF report of the file.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0516, POS_GUI_S0517, POS_GUI_S0521");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0516(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws FileNotFoundException *
	 ************************/
	public final void executeTestcase() throws FileNotFoundException, IOException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0516, POS_GUI_S0517, POS_GUI_S0521.", 1);
		/**
		 * Navigate to Report Templates.
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		/**
		 * Open Baton Default Report Template.
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");
		/**
		 * Click on Errors.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().contains("Errors") && null != elem.getAttribute("class")
					&& elem.getAttribute("class").contains("dijitTabContent")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Errors. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Edit Button.
		 */
		Browser.getBrowserInstance().delay(2);

		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1, "EQ", out, 1);
		/**
		 * Click on EBU Code from Available Columns.
		 */
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().trim().equals("EBU Code")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on EBU Codes. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on the forward arrow to move EBU Code from available to current column.
		 */
		Browser.getBrowserInstance().delay(1);
		WebElement moveRight = this.objBrowser.getDriverInstance().findElement(By.cssSelector("div.move_right"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Forward Arrow.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(moveRight), 1);
		
		/**
		 * Click on Save Button.
		 */

		int save = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Save Button.", 1, "EQ", save, 1);
		
		
		
		Navigator.navigateTo("TASKS");
		/**
		 * Edit the user preferences
		 */
		
		String reportID = RestApiCaller.accessRestApiCaller().getGivenReportTemplateId("Baton Default Report", null);
		
		JSONObject objSettings = new JSONObject();
		objSettings.put("EBUCodeOption", true);
		objSettings.put("reportTemplate", reportID);
		
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objSettings);
		Browser.getBrowserInstance().delay(3);
		/**
		 * Schedule File for verification.
		 */
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/FreezeFrameStreams/GeneratedStreams/FFflwr.m2v";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		File rmlFile = RestApiCaller.accessRestApiCaller().getRMLPath(	 FilePath1, "Task", "Baton Default Report");

        System.out.println("Generated RML: " + rmlFile.getAbsolutePath());

        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rmlFile, "Content Details");

        System.out.println(contentDetails);
        
       
        
        List<String> keys = Arrays.asList("EBU Code");
        
        
        boolean result = RMLParser.accessRMLParser().validateKeysInSection( contentDetails,"_Video Description Errors",keys );
        Set<String> ebuCodes = this.extractEBUCodes(contentDetails);
        int flag=0;
	       if(ebuCodes.contains("0070F") && ebuCodes.contains("0069F")) {
	    	   flag++;
	       }
        
        

        	
        System.out.println("Validation Result for " + FilePath1 + " → " + result);
        TLM.accessTLM().addReport("Validation VR_A_117 : "+  new File(FilePath1).getName()   +" . EBU Code should be displayed in the PDF report for Video Quality errors along with comma separated EBU Codes. ", 1, "EQ", result && flag==1 && commaValidator==1? 1 : 0, 1);
        
        
        
        // POS_GUI_S0516
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(FilePath1, "XLS");
        
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(FilePath1).getName() + ".xls");

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        
        String sheetName = "MPEG2 Video";

        boolean xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);

        TLM.accessTLM().addReport(
                "Validation POS_GUI_S0516 : " + new File(FilePath1).getName() +
                        ". EBU Code Column is  should be displayed in the xls report for Video Quality errors.'",
                1, "EQ",
                xlsResult ? 1 : 0,
                1
        );
        
        int commaSeparatedCount = 0;
        List<String> ebuCodesList = new ArrayList<>();
        String filePath = FolderName + File.separator + new File(FilePath1).getName() + ".xls";
        try (FileInputStream fis = new FileInputStream(FolderName + File.separator + new File(FilePath1).getName() + ".xls")) {

            Workbook workbook;
            if (filePath.toLowerCase().endsWith("xlsx")) {
                workbook = new XSSFWorkbook(fis);
            } else {
                workbook = new HSSFWorkbook(fis);
            }

            // 1️⃣ Get the subsheet
            Sheet sheet = workbook.getSheet("MPEG2 Video");
            if (sheet == null) {
                throw new RuntimeException("Sheet 'MPEG2 Video' not found");
            }

            // 2️⃣ Find EBU Code column index (from header row)
            Row headerRow = sheet.getRow(13); // Header row (row 14 in Excel)
            int ebuColumnIndex = -1;

            for (Cell cell : headerRow) {
                if ("EBU Code".equalsIgnoreCase(cell.getStringCellValue().trim())) {
                    ebuColumnIndex = cell.getColumnIndex();
                    break;
                }
            }

            if (ebuColumnIndex == -1) {
                throw new RuntimeException("EBU Code column not found");
            }

            // 3️⃣ Read values under EBU Code column
            for (int i = headerRow.getRowNum() + 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell cell = row.getCell(ebuColumnIndex);
                if (cell == null) continue;

                cell.setCellType(CellType.STRING);
                String value = cell.getStringCellValue().trim();

                if (!value.isEmpty()) {
                	ebuCodesList.add(value);
                }
                if (value.contains(",")) {
                    commaSeparatedCount++;
                }
            }

            workbook.close();
        }
        flag=0;
        if(ebuCodesList.contains("0070F") && ebuCodesList.contains("0069F")) {
	    	   flag++;
	       }
        
        TLM.accessTLM().addReport(
                "Validation POS_GUI_S0516 : " + new File(FilePath1).getName() +
                        ". EBU Codes are available in the xls report for Video Quality errors and also combined in a cell for single error cases'",
                1, "EQ",
                flag==1 && commaSeparatedCount ==1 ? 1 : 0,
                1
        );
        
        
		/**
		 * Navigate back to Report Template.
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		/**
		 * Delete the modified report Template.
		 */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Baton Default Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		/**
		 * Restore Deleted Report Template.
		 */
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
	}
	
	
	 public Set<String> extractEBUCodes(Map<String, Object> contentDetails) {
	        Set<String> ebuCodes = new LinkedHashSet<>();
	        traverse(contentDetails, ebuCodes);
	        return ebuCodes;
	    }

	    @SuppressWarnings("unchecked")
	    private static void traverse(Object obj, Set<String> ebuCodes) {
	    	if (obj instanceof Map) {
	            Map<String, Object> map = (Map<String, Object>) obj;

	            if (map.containsKey("EBU Code")) {
	                Object codeObj = map.get("EBU Code");

	                if (codeObj != null) {
	                    String codeStr = codeObj.toString().trim();

	                    if (!codeStr.isBlank()) {
	                        if (codeStr.contains(",")) {
	                        	commaValidator++;
	                            for (String code : codeStr.split(",")) {
	                                if (!code.trim().isEmpty()) {
	                                    ebuCodes.add(code.trim());
	                                }
	                            }
	                        } else {
	                            ebuCodes.add(codeStr);
	                        }
	                    }
	                }
	            }

	            // 🔁 Traverse deeper
	            for (Object value : map.values()) {
	                traverse(value, ebuCodes);
	            }
	        }
	        else if (obj instanceof List) {
	            for (Object item : (List<?>) obj) {
	                traverse(item, ebuCodes);
	            }
	        }
	    }
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0516, POS_GUI_S0517, POS_GUI_S0521.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String reportID = RestApiCaller.accessRestApiCaller().getGivenReportTemplateId("Detailed Report", null);
		
		JSONObject objSettings = new JSONObject();
		objSettings.put("EBUCodeOption", false);
		objSettings.put("reportTemplate", reportID);
		
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objSettings);

	}
}