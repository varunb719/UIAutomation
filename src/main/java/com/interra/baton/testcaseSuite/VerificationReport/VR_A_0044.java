package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.google.api.client.json.webtoken.JsonWebSignature.Parser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0044 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the PDF report in VR shows stream name properly if the path and name of the files is in unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0044");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0044(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0044.", 1);
	
		// Base path you provided
		String basePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
		                + File.separator + "BatonDump"
		                + File.separator + "WatchDump"
		                + File.separator + "watch_1";

		// 1️⃣ Create テスト folder inside watch_1
		String testFolderPath = basePath + File.separator + "テスト";

		File testFolder = new File(testFolderPath);
		if (!testFolder.exists()) {
		    testFolder.mkdirs();
		    System.out.println("Created folder: " + testFolderPath);
		}

		// 2️⃣ Copy small.mp3 into テスト folder
		String sourceFilePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+ "BatonDump"
		                       + File.separator + "TestStreams"
		                       + File.separator + "MXF"
		                       + File.separator + "10 minutes.mxf";

		SuiteUtility.accessSuiteUtility().filecopy(sourceFilePath, testFolderPath);

		// 3️⃣ Rename small.mp3 → こんにちは.mp3
		File oldFile = new File(testFolderPath + File.separator + "10 minutes.mxf");
		File newFile = new File(testFolderPath + File.separator + "こんにちは.mxf");

		boolean renameStatus = oldFile.renameTo(newFile);
		System.out.println("Rename success = " + renameStatus);	
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0044ReportTemplate", "copy", null);	 	   
		JSONObject json = new JSONObject();
		json.put("show_full_media_filepath", "true"); 
		String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_A_0044ReportTemplate", json);
		String Path = newFile.getAbsolutePath();
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Baton Default Report");
       
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0044 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	     
	    Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0044 ] : The values for the fields \"\"File name\"\" and the \"\"Content Path\"\" should be shown in unicode character in the PDF report. ",
	            1, "EQ", data.get("Content Full Path").contains(Path) ? 1 : 0, 1);
        
        
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0112 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0044ReportTemplate", null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			
				} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

}
