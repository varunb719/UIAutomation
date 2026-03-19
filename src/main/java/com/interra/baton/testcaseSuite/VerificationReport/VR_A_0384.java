package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.ccil.cowan.tagsoup.Parser;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0384 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “summary page” and “compact report summary” check box is disabled, then it is not displayed in the VR/PDF/XLS");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0384");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0384(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * Garima
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0384.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0384ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();
	    String template = "[{\"name\":\"Report\",\"type\":\"report\",\"children\":["
	            + "{\"name\":\"Summary Page\",\"type\":\"root\"},"
	            + "{\"name\":\"Compact Report Summary\",\"type\":\"root\"}"
	            + "]}]";
	    json.put("report_template", template);
	    
	    String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_A_0384ReportTemplate", json);

	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"Mpeg2TPTStreams"+ File.separator+"Aladin.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		RestApiCaller.accessRestApiCaller().configureReportDisplay("VR_A_0384ReportTemplate");
		// UI 
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		VerificationReport.accessVerificationReport().openVRInNewWindow("Aladin.mpg");
		TreeMap<String,String> Summarydetails =  VerificationReport.accessVerificationReport().getVRSumarryData(Path);	
		TLM.accessTLM().addReport("Validation VR_A_384: UI Summary Page should not visible if Report Template Compact report is unchecked  ", 1, "EQ", Summarydetails.isEmpty() ? 1 : 0, 1);
			
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("VR_A_0384ReportTemplate");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0384ReportTemplate");
		
		
		System.out.println(rml_filename.getAbsolutePath());
	
		RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
        TLM.accessTLM().addReport("Validation VR_A_384: Verification Summary should not visible if Report Template Compact report is unchecked  ", 1, "EQ", data.isEmpty() ? 1 : 0, 1);

        Map<String, List<Map<String, String>>> cReport = RMLParser.accessRMLParser().parseCompactReport(rml_filename);
        System.out.println("Conmpact Report : ");
        System.out.println(cReport);
        
       
        TLM.accessTLM().addReport("Validation VR_A_384: Content Deatils should not visible if Report Template Compact report is unchecked  ", 1, "EQ", cReport.isEmpty() ? 1 : 0, 1);
		
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
    	
    	String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
 		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
 		System.out.println(xlsDataMap);
        System.out.println();
        
        boolean excelShowsNoDataMessage = false;

        for (Map<Integer, List<Object>> sheet : xlsDataMap.values()) {
            for (List<Object> row : sheet.values()) {
                for (Object cell : row) {
                    if (cell != null && cell.toString().contains("No data to display")) {
                        excelShowsNoDataMessage = true;
                        break;
                    }
                }
                if (excelShowsNoDataMessage) break;
            }
            if (excelShowsNoDataMessage) break;
        }

        TLM.accessTLM().addReport("Validation VR_A_384 : Summary and Compact report template is not dumped in Excel sheet as well",1, "EQ",
            excelShowsNoDataMessage ? 1 : 0, 1 );
      
        String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        
        
        
        RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
               
        RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
        TLM.accessTLM().addReport( "Validation VR_A_384: Compact Report should be visible when using Detailed Report",1,"EQ", !data.isEmpty() ? 1 : 0,1);

        cReport = RMLParser.accessRMLParser().parseCompactReport(rml_filename);
        System.out.println("Conmpact Report : ");
        System.out.println(cReport);
        TLM.accessTLM().addReport( "Validation VR_A_384: Compact Report should be visible when using Detailed Report",1,"EQ", !cReport.isEmpty() ? 1 : 0,1);

	    
    	
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0116,VR_A_0384 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("AudioQualityChecks", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
	        RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0384ReportTemplate", null);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
