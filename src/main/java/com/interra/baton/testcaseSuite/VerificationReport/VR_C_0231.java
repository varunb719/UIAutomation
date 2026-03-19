package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0231 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the cadence info is correctly displayed in XLS report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0231");
		attributeMap.put("SVN_REVISION","");	
	}
	public VR_C_0231 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0231",1);
		
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "VR_C_0231");
			DescriptionValues.put("Summary:", "Test Plan From Scratch");
			DescriptionValues.put("Description:", "Test Plan Description");
			WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
			WorkflowstageAndDescription.put("Description", DescriptionValues);
			TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
			ArrayList<String> arr1 = new ArrayList<String>();
			ArrayList<String> arr2 = new ArrayList<String>();
			ArrayList<String> arr3 = new ArrayList<String>();
			ArrayList<String> arr4 = new ArrayList<String>();
			ArrayList<String> arr5 = new ArrayList<String>();
			arr1.add("Containers");
			arr2.add("Elementary Video Formats");
			arr3.add("Elementary Audio Formats");
			ElementeryFormats.put("Containers",arr1);
			ElementeryFormats.put("Elementary Video Formats",arr2);
			ElementeryFormats.put("Elementary Audio Formats",arr3);
		    Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
		    Testplan.accessTestplan().openTestplan("VR_C_0231");
			Testplan.accessTestplan().selectTestplanSection("Video Description");
		    TestplanNew.accessTestplanNew().setLogForFeature("Cadence");	
		    TestplanNew.accessTestplanNew().setCheckForFeature("Cadence");			    
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			
			
			String Path=SuiteUtility.accessSuiteUtility().getSharedStreamPath()+File.separator+"MPEG2PSStreams" + File.separator + "Turner" + File.separator + "Short Leverage Defects_3.mpg";
			    
			HashMap<String, String> taskMap = new HashMap<>();
			taskMap.put("media_file", Path);
	        taskMap.put("priority", "Normal");
	        taskMap.put("test_plan", "VR_C_0231");
	        taskMap.put("needed_cores", "2");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
			
			MonitorTask.accessMonitorTask().waitForTaskFinished();
			
			RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
	        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
			Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
			    
			String sheetName = "Compact Report";

			List<String> keys = Arrays.asList(
					"Cadence Pattern"
	        );
			boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
	      
	        TLM.accessTLM().addReport("Validation VR_C_0231 | 1 : " + new File(Path).getName() +".  Validation | VR_C_0231 |  Cadence Pattern exists  in  EXCEL Compact Report '", 1, "EQ",
	                xlsResult ? 1 : 0,1);

	        
			
	        sheetName = "MPEG2 Video(224)";

	        keys = Arrays.asList(
	    					"The Cadence for the video stream is 2-2",
	    					"Cadence Pattern (Encoded)"
	    					
	    	        );
	    	xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
	    	      
	        TLM.accessTLM().addReport("Validation VR_C_0231 |2 : " + new File(Path).getName() +".  Validation | VR_C_0231 |  Cadence Pattern exists  in  EXCEL MPEDG 2 Video  as Error '", 1, "EQ",
	    	                xlsResult ? 1 : 0,1);
		}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  try {
				RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0231", null);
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
