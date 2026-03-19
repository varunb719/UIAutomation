package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.apache.pdfbox.pdmodel.PDDocument;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG104 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that \"Compact Report\" shown in PDF report is correct for Package stream");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG104");
	}

	public POS_GUI_AG104(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG104", 1);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\ISMC\\DirecTV\\B000016581S0.ism";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Compact Report");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT/B000016581S0.ism.pdf";
		Map<String, String> coverPageData = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AG104 ] : cover Page Data is not available with compact PDF reports...",
				1, "EQ",coverPageData.size() , 0);
		
		try {
			File Filename = new File(filePath);
            PDDocument document = PDDocument.load(Filename);
            int pageCount = document.getNumberOfPages();
            System.out.println("Total Pages: " + pageCount);
            TLM.accessTLM().addReport(
    				" [ ALERTS | POS_GUI_AG104 ] : Compact report has limited data in PDF reports...",
    				1, "EQ",pageCount , 3);
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG104 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}
}
