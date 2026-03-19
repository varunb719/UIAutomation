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

public class VR_A_0389 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “Container → Format Specific Errors” check box is disabled, then format specific error related to container are not displayed in the PDF/XLS	\"Pre-requisite: All the logs and check for Mxf format specific features must be enabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0389");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0389(Browser browser) {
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
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0389.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0389ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();

	    String result = RestApiCaller.accessRestApiCaller().updateReportTemplateByRemovingSections("VR_A_0389ReportTemplate", List.of("Format Specific Errors"));   
	    
	    Testplan.accessTestplan().importTestplan("MXF_AllLogsFeatureEnabled.xml");
	
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "DolbyE"  + File.separator + "C0022.MXF";
	    
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "MXF_AllLogsFeatureEnabled");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0389 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	   
	
	    Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        String containerKey = contentDetails.keySet().stream()
                .filter(k -> k.contains("Container - MXF__MXF Errors"))
                .findFirst()
                .orElse(null);

        boolean exists = containerKey != null
                && contentDetails.get(containerKey).toString().contains("The RunIn in the MXF stream is Not Present") && contentDetails.get(containerKey).toString().contains("MXF Version in Partition Pack of Partitions from index")  ;
     
        TLM.accessTLM().addReport( "Validation | VR_A_0389 | Format Specific Error exists as Report Template check is enabled .",
        	    1, "EQ",exists?1:0 ,1);
        
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		

    
        String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        String sheetName = "MXF";
        
        List<String> keys = Arrays.asList(
                "The RunIn in the MXF stream is Not Present",
                "MXF Version in Partition Pack of Partitions from index",
                "MXF"
        );

        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, sheetName , keys );
        
        String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0389ReportTemplate");
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
        pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0389 | 4 ] : PDF Validation after Report template enable check for Format Specific Errors -- PDF - error  exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0,1 );
        contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        TLM.accessTLM().addReport( "Validation | VR_A_0389 | Container Errors | File Size error exists",
        	    1, "EQ", contentDetails.get("Container - MXF__MXF Errors") != null ? 1:0 ,0);
    

        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		keys = Arrays.asList(
                "The RunIn in the MXF stream is Not Present",
                "MXF Version in Partition Pack of Partitions from index ",
                "MXF"
        );
    
        excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        sheetName = "MXF";

		xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
      
        TLM.accessTLM().addReport("Validation VR_A_0389 | 5 : " + new File(Path).getName() +".  Validation | VR_A_0389 |  Format Specific Errors  not exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,0);
        
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0389 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0389", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0389ReportTemplate", null);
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
