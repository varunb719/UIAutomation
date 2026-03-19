package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG152 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on disabling following , pdf will be shown properly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG152");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG152(Browser browser) {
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
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG152.", 1);
		
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "POS_GUI_AG152ReportTemplate", "copy", null);	    
		   
		JSONObject json = new JSONObject();
		json.put("show_full_media_filepath", "false");
		json.put("show_cover_page", "false");
		json.put("show_toc", "false");
		String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("POS_GUI_AG152ReportTemplate", json);
		
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams" + File.separator + "testKO.gxf"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","POS_GUI_AG152ReportTemplate");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG152 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	     
	    Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0567 ] : PDF -- PDF File Contains full path ",
	            1, "EQ", data.containsKey("Content Full Path") ? 1 : 0, 0);
        Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContents);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : TAble of Content not visible if Table of Content  check disable in Report Template",
				1, "EQ",tableOfContents.isEmpty() ? 1 : 0, 1);
		
		Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        System.out.println("Cover Page Data : ");
        System.out.println(data1);
        JSONObject jo = new JSONObject(data1);
        String jsonString = jo.toString();
	        
	    TLM.accessTLM().addReport(
					" [ ALERTS | POS_GUI_S269 ] : TAble of Content not visible if Table of Content  check disable in Report Template",
					1, "EQ",data1.isEmpty() ? 1 : 0, 1);
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG152 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG152ReportTemplate", null);			
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}
		
		
	

}
