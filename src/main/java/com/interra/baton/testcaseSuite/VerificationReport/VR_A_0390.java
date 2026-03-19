package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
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

public class VR_A_0390 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “Container → Container Information check box is disabled, then information for container are not displayed in the PDF/XLS");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0390");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0390(Browser browser) {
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
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0390.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0390ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();
// For system level error - container error should be enabled -Discussed with hardeep and Ankit
	    String result = RestApiCaller.accessRestApiCaller().updateReportTemplateByRemovingSections("VR_A_0390ReportTemplate", List.of("Container Information"));
	    
	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0390");
//	    Navigator.navigateTo("PLANNER");
//	    Testplan.accessTestplan().openTestplan("VR_A_0390");
//	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
//	 // Step3: Go to Conformance checks under Conformance check settings.
//		 TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");	
//		 //Step4: Select 'Enable all' option.
//		 TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
//		 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("enable-all");		 
//		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();		
		
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
        + File.separator + "MXFStreams" 
        + File.separator + "DolbyE"    
        + File.separator + "C0022.MXF";
	    
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0390");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0390 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	   
	
	    Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        String containerKey = contentDetails.keySet().stream()
                .filter(k -> k.contains("Container - MXF__Information"))
                .findFirst()
                .orElse(null);

        Map<String, String> expectedKeys = new HashMap<>();
        expectedKeys.put("Operational Pattern", null);
        expectedKeys.put("Random Index Pack", null);
        expectedKeys.put("Streamable File", null);

        boolean result1 = validateInformationKeysAndValues(
                contentDetails,
                "Container - MXF__Information",
                expectedKeys
        );
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS", null);
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		

    
        String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        String sheetName = "MXF";
        
        List<String> keys = Arrays.asList(
                "The number of audio track(s) are 8",
                "System Level"
        );

        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "MPEG2 Transport", keys );
        
        String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0390ReportTemplate");
        
        VerificationReport.accessVerificationReport().configureReportDisplay("VR_A_0390ReportTemplate");
        
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0390 | 4 ] : PDF Validation after Report template enable check for container -- PDF - error  exists",
	            1, "EQ", exists ? 1 : 0,1 );
        contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        TLM.accessTLM().addReport( "Validation | VR_A_0390 | Container Errors | File Size error exists",
        	    1, "EQ", contentDetails.get("Container - MXF__Information") != null ? 1:0 ,0);
    

        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		keys = Arrays.asList(
                "The number of audio track(s) are 8",
                "System Level"
        );
    
        excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        sheetName = "MXF";

      
        List<String> columnsToCheck = Arrays.asList("The first Transport packet does not contain PAT", "Valid PSI Info not detected" , "Conformance");

		xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,    keys  );
		TLM.accessTLM().addReport("Validation VR_A_0390 |  " + new File(Path).getName() +".  Validation | VR_A_0390 | Container Errors - System Level not exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,0);
        
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0390 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0390", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0390ReportTemplate", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

	public static boolean validateInformationKeysAndValues(
	        Map<String, Object> contentDetails,
	        String sectionNameContains,
	        Map<String, String> expectedKeyValues
	) {
	    boolean finalStatus = true;

	    // 1️⃣ Find section key
	    String infoKey = contentDetails.keySet().stream()
	            .filter(k -> k.contains(sectionNameContains))
	            .findFirst()
	            .orElse(null);

	    if (infoKey == null) {
	        TLM.accessTLM().addReport(
	                "Validation: Section '" + sectionNameContains + "' not found",
	                1, "EQ", 0, 1
	        );
	        return false;
	    }

	    Object sectionObj = contentDetails.get(infoKey);

	    if (!(sectionObj instanceof Map)) {
	        TLM.accessTLM().addReport(
	                "Validation: Section '" + sectionNameContains + "' is not Information type",
	                1, "EQ", 0, 1
	        );
	        return false;
	    }

	    Map<?, ?> infoMap = (Map<?, ?>) sectionObj;

	    // 2️⃣ Validate keys & values
	    for (Map.Entry<String, String> entry : expectedKeyValues.entrySet()) {
	        String expectedKey = entry.getKey();
	        String expectedValue = entry.getValue();

	        boolean keyExists = infoMap.containsKey(expectedKey);
	        boolean valueMatches = false;

	        if (keyExists && expectedValue != null) {
	            Object actualVal = infoMap.get(expectedKey);
	            valueMatches = actualVal != null
	                    && actualVal.toString().contains(expectedValue);
	        }

	        boolean pass = expectedValue == null
	                ? keyExists
	                : (keyExists && valueMatches);

	        TLM.accessTLM().addReport(
	                "Validation: [" + sectionNameContains + "] " +
	                        expectedKey +
	                        (expectedValue != null ? " = " + expectedValue : " exists"),
	                1, "EQ",
	                pass ? 1 : 0,
	                1
	        );

	        if (!pass) finalStatus = false;
	    }

	    return finalStatus;
	}

}
