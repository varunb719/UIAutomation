package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.ccil.cowan.tagsoup.Parser;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0117 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the Start and End column are displayed in the PDF report for Audio Quality Errors"
				+ "Verify that the Start and End column are displayed in the xls report for Audio Quality Errors");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0116,VR_A_0117");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0117(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0116,VR_A_0117.", 1);

	    ReportTemplates.accessReportTemplates().ImportReportTemplate("TestPDF_ReportTemplate", true);
	    Testplan.accessTestplan().importTestplan("AudioQualityChecks.xml");

	    // ---- Add both files here ----
	    String base = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    List<String> mediaFiles = Arrays.asList(
	        base + "\\StreamsForQualityChecks\\InternallyGenerated\\AudioQualityChecks\\All_audioQualityCheck1.aiff",
	        base + "\\BatonDemoStreams\\Launch\\Demo1_color_blackb_blackf-freeze-silence-tone\\Launch_color_blackb_blackf-freeze-silence-tone.vob"
	    );

	    List<String> keys = Arrays.asList("Start", "End");
	    
	    for (String mediaPath : mediaFiles) {
	        this.objBrowser.objTLM.addReport("[ Testcase ] Processing Media: " + mediaPath, 1);

	        HashMap<String, String> taskMap = new HashMap<>();
	        taskMap.put("media_file", mediaPath);
	        taskMap.put("priority", "Normal");
	        taskMap.put("test_plan", "AudioQualityChecks");
	        taskMap.put("needed_cores", "2");

	        RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

	        File rmlFile = RestApiCaller.accessRestApiCaller().getRMLPath(	 mediaPath, "Task", "TestPDF_ReportTemplate");

	        System.out.println("Generated RML: " + rmlFile.getAbsolutePath());

	        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rmlFile, "Content Details");

	        System.out.println("Content Details: " + contentDetails);

	        boolean result = RMLParser.accessRMLParser().validateKeysInSection( contentDetails,"_Audio Quality Errors",keys );

	        System.out.println("Validation Result for " + mediaPath + " → " + result);
	        TLM.accessTLM().addReport("Validation VR_A_117 : "+  new File(mediaPath).getName()   +" . Start and end columns should be displayed in the PDF report for audio Quality errors. ", 1, "EQ", result ? 1 : 0, 1);
	        
	        // VR_A_116
	        
	        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaPath, "XLS");
	        
	        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
			Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(mediaPath).getName() + ".xls");
			

			System.out.println(xlsDataMap.keySet());
	        System.out.println();
	    
	        String excelFileName = new File(mediaPath).getName() + ".xls";

	        // ----------------------
	        // XLS VALIDATION LOGIC
	        // ----------------------
	        String sheetName;

	        if (mediaPath.toLowerCase().endsWith(".aiff")) {
	            sheetName = "AIFF Audio";
	        } else {
	            sheetName = "AC3 Audio(128)";
	        }

	        boolean xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);

	        TLM.accessTLM().addReport(
	                "Validation VR_A_116 : " + new File(mediaPath).getName() +
	                        ". Start and end columns should be displayed in the xls report for audio Quality errors.'",
	                1, "EQ",
	                xlsResult ? 1 : 0,
	                1
	        );

	        
	        

	    }
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0116,VR_A_0117 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("AudioQualityChecks", null);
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
