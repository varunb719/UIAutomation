package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class POS_GUI_AG153 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","If no page selected except Flashiness and cover page in Report Template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG153");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG153(Browser browser) {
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
		
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG153.", 1);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "POS_GUI_AG153ReportTemplate", "copy", null);	    
		JSONObject json = new JSONObject();		
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		List<String> disableAllExceptFlashiness = List.of(
			    "Summary Page", "Compact Report Summary", "Comments","Content Layout","Timeline","Statistics", "Container","Video",
			    "Audio","Data","Image","SCTE", "Scene Change" );
		String result = RestApiCaller.accessRestApiCaller().updateReportTemplateByRemovingSections("POS_GUI_AG153ReportTemplate", disableAllExceptFlashiness);
		json.put("show_full_media_filepath", "true");
		json.put("show_cover_page", "true");
		json.put("show_toc", "true");
		String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("POS_GUI_AG153ReportTemplate", json);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams" + File.separator + "testKO.gxf"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","POS_GUI_AG153ReportTemplate");
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG153 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	     
	   
        Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG153 ] :Verification Summary not exists as its deisable in report template ",
	            1, "EQ",  (data == null || data.isEmpty()) ? 1 : 0, 1);
        Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
        
        System.out.println(tableOfContents);
        boolean tocValid =
                tableOfContents.keySet().stream()
                        .map(k -> k.replaceFirst("^\\d+\\.\\s*", "").trim())
                        .anyMatch(k -> k.equalsIgnoreCase("PSE Video Flash Report"));

        TLM.accessTLM().addReport("TOC should contain only PSE Video Flash Report", 1, "EQ", tocValid ? 1 : 0, 1    );		
        Map<String, String> flashCover =
                RMLParser.accessRMLParser().getFlashinessCoverData(rml_filename);

        boolean flashCoverValid =
                flashCover.containsKey("File Name") &&
                flashCover.containsKey("Testplan") &&
                flashCover.containsKey("PSE Guideline") &&
                flashCover.containsKey("Result");

        TLM.accessTLM().addReport("Flashiness cover page should be present in RML",1, "EQ", flashCoverValid ? 1 : 0,1);

		        
        Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);

        boolean coverPageValid =
               data1.containsKey("File Name")
            && data1.containsKey("Testplan")
            && data1.containsKey("Started At")
            && data1.containsKey("Completed At")
            && data1.containsKey("Result");

        TLM.accessTLM().addReport("Cover Page should be visible with mandatory fields",1, "EQ", coverPageValid ? 1 : 0,1);
			    
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG153 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG153ReportTemplate", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
