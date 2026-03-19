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
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0567 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if the check of “show complete Media file path” is enabled then complete file path is displayed in the PDF/XLS report"
				);
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0567");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0567(Browser browser) {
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
		
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0567.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0567ReportTemplate", "copy", null);	    
	   
		JSONObject json = new JSONObject();
		json.put("show_full_media_filepath", "true"); 
		String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_A_0567ReportTemplate", json);
		
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams" + File.separator + "testKO.gxf"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0567ReportTemplate");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0567 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	     
	    Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0567 ] : PDF -- PDF File Contains full path ",
	            1, "EQ", data.get("Content Full Path").contains(Path) ? 1 : 0, 1);
	  
        
	    RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		    
        String excelFileName = new File(Path).getName() + ".xls";
        
        String sheetName = "Summary";
        
        List<String> keys = Arrays.asList(
                Path
        );

        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, sheetName , keys );

        TLM.accessTLM().addReport("Validation VR_A_0567 : " + new File(Path).getName() +".  Validation | VR_A_0567 |  Full Path exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,1);
      
        
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0567 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0567", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0567ReportTemplate", null);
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
