package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0655 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verified that cadence pattern (under video description) is displayed at readable format at PDF and XLS format.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0655"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0655(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0655.",1);
		 try {
			 
			Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0655");
			Testplan.accessTestplan().openTestplan("VR_A_0655");
			Testplan.accessTestplan().selectTestplanSection("Video Quality");
			
			
			TestplanNew.accessTestplanNew().setLogForFeature("Cadence Break");
			TestplanNew.accessTestplanNew().setCheckForFeature("Cadence Break");
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();		
			String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "StreamsForQualityChecks" + File.separator + "InternallyGenerated" + File.separator + "VideoQualityChecks" + File.separator + "CadenceBreak" + File.separator + "tens_2f_300.m2v";
			HashMap<String, String> taskMap = new HashMap<>();
			taskMap.put("media_file", Path);
			taskMap.put("priority", "Normal");
			taskMap.put("test_plan", "VR_A_0655");
			taskMap.put("needed_cores", "2");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
			
			MonitorTask.accessMonitorTask().waitForTaskFinished();
	    	String TaskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
	    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	    	String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    	TLM.accessTLM().addReport("Validation | Testcase | VR_A_655| 4 ] : PDF Validation  PDF -   exists",
	      	            1, "EQ", new File(pdfPath).exists() ? 1 : 0,1 );
	    	File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Baton Default Report");
	    	
	    
	        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
	        System.out.println("Content Details : ");
	        System.out.println(contentDetails);
	        
	        Map<String, String> mpegInfo = null;

		     for (String key : contentDetails.keySet()) {
		         if (key.replaceAll("\\s+", "").endsWith("MPEG2Video__Information")) {
		             mpegInfo = (Map<String, String>) contentDetails.get(key);
		             break;
		         }
		     }
	
		     if (mpegInfo == null) {
		         TLM.accessTLM().addReport("FAIL: MPEG2 Video Information section not found", 0, "EQ", 0, 1);
		         return;
		     }
	        boolean cadenceOK = mpegInfo.containsKey("Cadence Pattern (Encoded)") && mpegInfo.containsKey("Cadence Pattern (Source)") && mpegInfo.containsKey("Cadence Change (Source)");
	        TLM.accessTLM().addReport("Validate Cadence Pattern (Encoded) and Cadence Pattern (Source)--  exist in MPEG2 Video Information", 1, "EQ", cadenceOK ? 1 : 0, 1);

	        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
	        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
			Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
			    
	        String excelFileName = new File(Path).getName() + ".xls";

	        // ----------------------
	        // XLS VALIDATION LOGIC
	        // ----------------------
	        String sheetName = "MPEG2 Video";
	        
	        List<String> keys = Arrays.asList(
	                "Cadence Pattern (Encoded)",
	                "Cadence Pattern (Source)",
	                "Cadence Change (Source)",
	                "Cadence Pattern (Source) Percentage"
	                );

	        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "MPEG2 Video", keys );
	        TLM.accessTLM().addReport("Validation VR_A_0655 | 5 : " + new File(Path).getName() +".  Validation | VR_A_0655 | Telecine data exists  in  EXCEL when TP check is enabled '", 1, "EQ",
	                xlsResult ? 1 : 0,1);
	        
	        
		 } catch (Exception e) {
             TLM.accessTLM().addReport("FAIL: Exception during execution — " + e.getMessage(), 0, "EQ", 0, 1);
             e.printStackTrace();
         }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0655.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0655", null);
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
