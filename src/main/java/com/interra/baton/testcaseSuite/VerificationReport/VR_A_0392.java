package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0392 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “Video → Video Conformance Error” check box is disabled, then errors related to video are not displayed in the PDF/XLS");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0392");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0392(Browser browser) {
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
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0392.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0392ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();

	    String result = RestApiCaller.accessRestApiCaller().updateReportTemplateByRemovingSections("VR_A_0392ReportTemplate", List.of("Video Conformance Errors"));
	    
	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0392");
	    Navigator.navigateTo("PLANNER");
	    Testplan.accessTestplan().openTestplan("VR_A_0392");
	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
	    TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");	
		 //Step4: Select 'Enable all' option.
		TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("enable-all");		 
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();		
		
	
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MPEG2VideoStreams" + File.separator + "2ii" + 
	    File.separator 
	    + "LG"+ File.separator + "missusa.m2v";
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0392");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0392 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	   
	
	    Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        String containerKey = contentDetails.keySet().stream()
                .filter(k -> k.contains("MPEG2 Video__Conformance Errors"))
                .findFirst()
                .orElse(null);

        
        boolean exists = containerKey != null && contentDetails.get(containerKey).toString().contains("Video sequence does not end with sequence end code") && contentDetails.get(containerKey).toString().contains("Vertical Motion Vector -1(full pel) was found to be out of picture boundary");
        TLM.accessTLM().addReport( "Validation | VR_A_0392 | VIDEO Conformance ERROR showing  ",  1, "EQ",exists?1:0 ,1);
        
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		    
        String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        String sheetName = "MPEG2 Video";
        
        List<String> keys = Arrays.asList(
                "Video sequence does not end with sequence end code",
                "Conformance",
                "Vertical Motion Vector -1(full pel) was found to be out of picture boundary"
        );

        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "MPEG2 Video", keys );
        TLM.accessTLM().addReport("Validation VR_A_0392 | 5 : " + new File(Path).getName() +".  Validation | VR_A_0392 | Video Conformance  Errors  exists  in  EXCEL when Report template check is enabled '", 1, "EQ",
                xlsResult ? 1 : 0,1);
        String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0392ReportTemplate");
        
        VerificationReport.accessVerificationReport().configureReportDisplay("VR_A_0392ReportTemplate");
      
      	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0392| 4 ] : PDF Validation after Report template enable check for Format Specific Errors -- PDF - error  exists",
      	            1, "EQ", new File(pdfPath).exists() ? 1 : 0,1 );
      
        contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        TLM.accessTLM().addReport( "Validation | VR_A_0392 | Video Errors | Conformance  error not exists",
        	    1, "EQ", contentDetails.get("MPEG2 Video__Conformance Errors") != null ? 1:0 ,0);
    

        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");		
    
        excelFileName = new File(Path).getName() + ".xls";
        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        sheetName = "MPEG2 Video";

      
        List<String> columnsToCheck = Arrays.asList( "Video sequence does not end with sequence end code","Conformance", "Vertical Motion Vector -1(full pel) was found to be out of picture boundary"      );

		Map<Integer, List<Object>> sheetData = xlsDataMap.get("MPEG2 Video");

		xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  "MPEG2 Video",    keys  );
        
        TLM.accessTLM().addReport("Validation VR_A_0392 : " + new File(Path).getName() +".  Validation | VR_A_0392 | Video Conformance Errors not exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,0);
        
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0392 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0392", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0392ReportTemplate", null);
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
