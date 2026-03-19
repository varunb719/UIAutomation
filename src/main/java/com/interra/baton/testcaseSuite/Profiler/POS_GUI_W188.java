package com.interra.baton.testcaseSuite.Profiler;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W188 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that when Xls report of a profiled task is opened then it should display “Profile Report” text in the “Summary” sheet of the XlS report.>");
		attributeMap.put("JIRA_ID", "BTN-36825");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W188");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W188 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ REPORT | executeTestcase ] : Execution initiated for POS_GUI_W188.", 1);
		/**
		 * Delete earlier profile tasks as it is a pre-requisite.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/**
		 * Profile a task.
		 */
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator
				+ "Mpeg2TPTStreams" + File.separator + "201108144754r.m2t", new String[] { "ALL" });
		/** Wait for profiling. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			if (null != elm.getAttribute("src") && elm.getAttribute("src").contains("dots-three-vertical.png")) {
				if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")){
				elm.click();
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : Successfully clicked on the dots", 1);
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj())) {
			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("excel.png")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Excel Report. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Read in excel file.
		 */
		String filepath = "C:" + File.separator + "Users" + File.separator + System.getProperty("user.name")
				+ File.separator + "Downloads" + File.separator + "TP_Exports" + File.separator
				+ "201108144754r_m2t.xls";
		File excelFile = new File(filepath);
		try {
			if (!excelFile.exists()) {
				throw new FileNotFoundException();
			}
		} catch (Exception e) {
		}
		try {
			FileInputStream inputStream = new FileInputStream(excelFile);
			HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
			HSSFSheet sheet = workbook.getSheet("Summary");
			int flag = 0;
			int rowCount = sheet.getLastRowNum() - sheet.getFirstRowNum();
			outer: for (int i = 0; i < rowCount + 1; i++) {
				HSSFRow row = sheet.getRow(i);
				if (row != null) {
					// Create a loop to print cell values in a row
					for (int j = 0; j < row.getLastCellNum(); j++) {
						// Print Excel data in console
						if (row.getCell(j).getStringCellValue().contains("Profile Report")) {
							flag++;
							break outer;
						}
					}
				}
			}
			// Close the input stream.
			inputStream.close();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Profile Report text is found in Summary Sheet .  ",
					1, "EQ", flag, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport(
					"[MESS | executeTestcase] : Exception occured in finding the text on Summary Sheet. ", 1);
		}
		/**
		 * Delete the xls file created in Downloads
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder("C:" + File.separator + "Users" + File.separator
				+ System.getProperty("user.name") + File.separator + "Downloads" + File.separator + "TP_Exports");
		if (excelFile.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : File still exists. ", 1);
			excelFile.delete();
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Execution completed . ", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W188.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
