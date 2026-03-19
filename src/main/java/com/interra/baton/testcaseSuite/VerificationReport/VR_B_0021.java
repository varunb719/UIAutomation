package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_B_0021 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that scheduled with option should be reported in reports also.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0021");
		attributeMap.put("SVN_REVISION", "BTN-48674");
	}

	public VR_B_0021(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_B_0021", 1);	
		
		HashMap<String, String> taskMap = new HashMap<>();
		String path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+ File.separator+ "MXF"+ File.separator+ "10 minutes.mxf";
		taskMap.put("media_file", path);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "AllFormatTestPlan");
		taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);			
		SuiteUtility.accessSuiteUtility().exportSystemInformation();	
		String versionVal = SuiteUtility.accessSuiteUtility().getInstallationInfoValue("version");		
		System.out.println(versionVal);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
			
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "JSON");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "BVR");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "XML");
		
		
		String jsonPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(path).getName() + ".json";

		String ScheduledWithJSON = ParseObject.validateJsonFileKeyExists(jsonPath, "Scheduled with");		
	    TLM.accessTLM().addReport(" [ VerificationReport | Testcase | VR_B_0021 | 1 ] :JSON -- Not Visible schedule with option .",1,"EQ",ScheduledWithJSON == null ? 0:1, 0);
	    	    
	    String BVRPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(path).getName() + ".bvr";
	    
	    Document doc = null;
		try {
			doc = XmlUtils.loadXml(BVRPath);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    boolean ScheduledWithBVR = XmlUtils.keyExistsInXml(doc, "Scheduled with");

	    TLM.accessTLM().addReport("Validation  | Testcase | VR_B_0021 | 2 ] : BVR -- BVR should not contains key  'Scheduled with'", 1, "EQ", ScheduledWithBVR ? 1 : 0,0 );
	    

	    
	    String XMLPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(path).getName() + ".xml";
	    try {
			doc = XmlUtils.loadXml(XMLPath);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    boolean ScheduledWithXML = XmlUtils.keyExistsInXml(doc, "Scheduled with");


		
	    TLM.accessTLM().addReport("Validation  | Testcase | VR_B_0021  | 3 ] : XML -- XML should not contains key  'Scheduled with'", 1, "EQ", ScheduledWithXML ? 1 : 0,0 );
	    

	    String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_B_0021 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(path, "Task", "Detailed Report");
	
		System.out.println(rml_filename.getAbsolutePath());
        
		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		System.out.println("Verification Summary : ");
		System.out.println(data);
		
		
		String ScheduledWithPDF_RML  = data.get("Scheduled with");
		TLM.accessTLM().addReport(" [ VerificationReport | Testcase | VR_B_0021  | 4] :PDF -- schedule with option visible in PDF.",1,"EQ",ScheduledWithPDF_RML.equals(versionVal) ? 1:0, 1);
		    
	    
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(path).getName() + ".xls");
		
		List<String> keys = Arrays.asList("Scheduled with");
    
        String excelFileName = new File(path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        String sheetName = "Summary";

        boolean xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);

        TLM.accessTLM().addReport(
                "Validation VR_B_0021 | 5 : " + new File(path).getName() +
                        ".  schedule with option visible in  EXCEL'",
                1, "EQ",
                xlsResult ? 1 : 0,
                1
        );

	    
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0021 ..... ", 1);
		try {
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
