package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_A_0093 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that \"PDF Report\"/Excel report/XML report\" button present in Profiled Report works properly for unicode name stream.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0093");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0093(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_A_0093", 1);	
		
		String basePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
                + File.separator + "BatonDump"
                + File.separator + "WatchDump"
                + File.separator + "watch_1";

		// 1️⃣ Create テスト folder inside watch_1
		String testFolderPath = basePath;
		
		File testFolder = new File(testFolderPath);
		if (!testFolder.exists()) {
		    testFolder.mkdirs();
		    System.out.println("Created folder: " + testFolderPath);
		}
		String sourceFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
		        + File.separator + "MXFStreams"
		        + File.separator + "MediaSet"
		        + File.separator + "MDS_SD_dolby_10_2.mxf";
	
		SuiteUtility.accessSuiteUtility().filecopy(sourceFilePath, testFolderPath);
		
		// 3️⃣ Rename small.mp3 → こんにちは.mp3
		File oldFile = new File(testFolderPath + File.separator + "MDS_SD_dolby_10_2.mxf");
		File newFile = new File(testFolderPath + File.separator + "こんにちは.mxf");
		testFolderPath = testFolderPath + File.separator + "こんにちは.mxf";
		boolean renameStatus = oldFile.renameTo(newFile);
		System.out.println("Rename success = " + renameStatus);	

		HashMap<String, String> taskMap = new HashMap<>();


		RestApiCaller.accessRestApiCaller().createProfiles(testFolderPath, null);					
		Profiler.accessProfiler().waitForTaskFinished();
			
		RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(testFolderPath, "pdf");
		RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(testFolderPath, "xls");
		RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(testFolderPath, "xml");
		
		String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(testFolderPath).getName() + ".pdf";
		String XMLPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(testFolderPath).getName() + ".xml";
		String XLSPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(testFolderPath).getName() + ".xls";
		
		// PDF
		TLM.accessTLM().addReport("Validation | VR_A_0093 : PDF exists and size > 0", 1, "EQ", (new File(pdfPath).exists() && new File(pdfPath).length() > 0) ? 1 : 0, 1);
		// XML
		TLM.accessTLM().addReport("Validation | VR_A_0093 : XML exists and size > 0", 1, "EQ", (new File(XMLPath).exists() && new File(XMLPath).length() > 0) ? 1 : 0, 1);
		// XLS
		TLM.accessTLM().addReport("Validation | VR_A_0093 : XLS exists and size > 0", 1, "EQ", (new File(XLSPath).exists() && new File(XLSPath).length() > 0) ? 1 : 0, 1);
	
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0093 ..... ", 1);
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
