package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0658 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the reports are opening fine for files having Dark metadata error in versions 7.0 and later.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0658"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0658(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0658.",1);
		 try {
			 
			Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0658");
			Testplan.accessTestplan().openTestplan("VR_A_0658");
			Testplan.accessTestplan().selectTestplanSection("MXF");
			TestplanNew.accessTestplanNew().setCheckForFeature("Dark Metadata");
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();		
			
			String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "Jetix" + File.separator +  "Do Not accept.mxf";
			HashMap<String, String> taskMap = new HashMap<>();
			taskMap.put("media_file", Path);
			taskMap.put("priority", "Normal");
			taskMap.put("test_plan", "VR_A_0658");
			taskMap.put("needed_cores", "2");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
			
			MonitorTask.accessMonitorTask().waitForTaskFinished();
			
			Navigator.navigateTo("TASKS");
			Map<String,ArrayList<String>> map=VerificationReport.accessVerificationReport().openVRInNewWindow("Do Not accept.mxf");
			
			HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
					VerificationReport.accessVerificationReport().getSpecificNodeErrors("MXF");
			System.out.println(data2);
			int result = 0;
			
			if(data2.get("MXF").get("19 (10)").get("description").
					equals(SuiteUtility.accessSuiteUtility().getValue("\"Dark Metadata with UL '06.0e.2b.34.01.01.01.05.06.01.01.04.05.40.04.00' found in the MXF stream."
							+ " Specified criteria: Report as Serious if  'Dark Metadata' is Present.\"")))
					{

					result = 1 ;
				
			}
			TLM.accessTLM().addReport("[REPORT | Testcase] : Start and End column display the timecode in SMPTE format (hh:mm:ss:frame) correctly.",1,"EQ",result, 1);
		
			VerificationReport.accessVerificationReport().closeVRInNewWindow(map);
			
	    	String TaskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
	    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	    	String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    	TLM.accessTLM().addReport("Validation | Testcase | VR_A_655| 4 ] : PDF Validation  PDF -   exists",
	      	            1, "EQ", new File(pdfPath).exists() ? 1 : 0,1 );
	    	File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Baton Default Report");   	
	    
	       
	        Map<String, String> mpegInfo = null;
	        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
	        System.out.println("Content Details : ");
	        System.out.println(contentDetails);
	        String containerKey = contentDetails.keySet().stream()
	                .filter(k -> k.contains("Container - MXF__MXF Errors"))
	                .findFirst()
	                .orElse(null);

	        boolean exists = containerKey != null
	                && contentDetails.get(containerKey).toString().contains("Dark Metadata with UL '06.0e.2b.34.01.01.01.05.06.01.01.04.05.40.04.00' found in the MXF stream.Specified criteria: Report as Serious if 'Dark Metadata' is Present.") 
	                  ;
	     
	        TLM.accessTLM().addReport( "Validation | VR_A_0658 |  'Dark Metadata' error exist .",
	        	    1, "EQ",exists?1:0 ,1);
	        
		     
	       
	        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
	        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
			Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
			    
	        String excelFileName = new File(Path).getName() + ".xls";

	        // ----------------------
	        // XLS VALIDATION LOGIC
	        // ----------------------
	        String sheetName = "Container - MXF__MXF Errors";
	        
	        List<String> keys = Arrays.asList(
	                "Dark Metadata with UL '06.0e.2b.34.01.01.01.05.06.01.01.04.05.40.04.00' found in the MXF stream",
	                "Specified criteria: Report as Serious if 'Dark Metadata' is Present"
	                );

	        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "MXF", keys );
	        TLM.accessTLM().addReport("Validation VR_A_0658 | 5 : " + new File(Path).getName() +".  Validation | VR_A_0658 | Data MEtadata exists  in  EXCEL when TP check is enabled '", 1, "EQ",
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0658.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0658", null);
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
