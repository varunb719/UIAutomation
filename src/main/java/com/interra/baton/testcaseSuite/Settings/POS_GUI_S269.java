package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.pdfbox.pdmodel.PDDocument;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S269 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if Default Compact Report Template is Chosen as Report Template then only Summary Page Should be Displayed in PDF Reports");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S269");
	}

	public POS_GUI_S269(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S269", 1);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Compact Report");
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT/CSM_MultitaskingKids.mpg.pdf";
		Map<String, String> coverPageData = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : cover Page Data is not available with compact PDF reports...",
				1, "EQ",coverPageData.size() , 0);
		
		try {
			File Filename = new File(filePath);
            PDDocument document = PDDocument.load(Filename);
            int pageCount = document.getNumberOfPages();
            System.out.println("Total Pages: " + pageCount);
            TLM.accessTLM().addReport(
    				" [ ALERTS | POS_GUI_S269 ] : Compact report has limited data in PDF reports...",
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S269 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
	}
}
