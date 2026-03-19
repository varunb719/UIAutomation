package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0777 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that “Report internal errors of Photon as” dropdown in Related settings of Photon Compliance should be available and properly displyed in PDF/XLS.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0777");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0777(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * POS_GUI_S774
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0777.", 1);
		try {
			
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "VR_A_0777");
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
			ElementeryFormats.put("Containers",arr1);
			Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in create  test plan. ", 1);
		}
		Testplan.accessTestplan().openTestplan("VR_A_0777");
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("PhotonCompliance");
		TestplanNew.accessTestplanNew().setLogForFeature("PhotonCompliance");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();			
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 // Step3: Go to Conformance checks under Conformance check settings.
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");	
			 //Step4: Select 'Enable all' option.
		TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("enable-all");		 
		TestplanNew.accessTestplanNew().clickOnSaveChanges();			
			
		
		String Path = SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\Supplemental_1.3\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2\\PKL_13723521-0021-44aa-8375-ac600c5bad5d.xml";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0777");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		 WebUtility.accessWebUtility().delayForPageLoad();
		 VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap2=VerificationReport.accessVerificationReport().getAllErrors();
		 int count=0;
		    
		 for(String s1:ourmap2.keySet()) {
			 for(String s2:ourmap2.get(s1).keySet()) {
	    		 if(ourmap2.get(s1).get(s2).get("synopsis").contains("Photon IMF Compliance Error")) {
	    			 count++;
	    			 break;
	    		 }
	    	 }
	    	
	     }
		 TLM.accessTLM().addReport("errors related to Photons Compliance will be reported in file", 1, "EQ",count, 1);
		 
		 File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		         
		 Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
	        System.out.println("Content Details : ");
	        System.out.println(contentDetails);
	        String containerKey = contentDetails.keySet().stream()
	                .filter(k -> k.contains("Container - Interoperable Master Format__Container Errors"))
	                .findFirst()
	                .orElse(null);

	        boolean exists = containerKey != null
	                && contentDetails.get(containerKey).toString().contains("Specified criteria: Report as Serious if Photon Compliance error detected.");
	        TLM.accessTLM().addReport( "Validation | VR_A_0777 | Container Errors | Photon Compliance Error exist ",
	        	    1, "EQ",exists?1:0 ,1);


        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
        Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		System.out.println(xlsDataMap);

        List<String> keys = Arrays.asList(
                "Interoperable Master Format",
                "Photon IMF Compliance Error.",
                "Photon Compliance",
                "Serious"
                );
    
		String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
		String sheetName = "Interoperable Master Form";

		boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
      
        TLM.accessTLM().addReport("Validation VR_A_0777  : " + new File(Path).getName() +".  Validation | VR_A_0777 |  Video Duration Info and Errors exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,1);
                
        
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0112 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
//			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0777", null);
//			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
//			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
//	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
//	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
//	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			
			
				} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
