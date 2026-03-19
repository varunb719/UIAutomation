package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.ccil.cowan.tagsoup.Parser;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0385 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “content layout” check box is disabled, then it is not displayed in the VR/PDF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0385");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0385(Browser browser) {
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
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0385.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0385ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();

	    String template =
	            "[{\"name\":\"Report\",\"type\":\"report\",\"children\":[" +
	                "{\"name\":\"Content Layout\",\"type\":\"root\"}" +
	            "]}]";

	    json.put("report_template", template);

	    String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_A_0385ReportTemplate", json);
	    
	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0385");
	    Navigator.navigateTo("PLANNER");
	    Testplan.accessTestplan().openTestplan("VR_A_0385");
	    TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		
		TLM.accessTLM().addReport("Setting check for content layout", 1, "EQ", 1, 
		TestplanNew.accessTestplanNew().setCheckForFeature("ContentLayout"));
		
		TLM.accessTLM().addReport("Setting log for content layout", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().setLogForFeature("ContentLayout"));
		
		TLM.accessTLM().addReport("Clicking to expland dropdown for selecting video", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Define", 1));
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Video");
		
		
		TLM.accessTLM().addReport("Clicking on add button", 1, "EQ", 1,
				WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='addActionButtonSpan']"))));
		TLM.accessTLM().addReport("Clicking to expland dropdown for selecting TRack Ids in dropdown", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("For Track IDs", 1));
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Living Hold");
		 
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("HHr").get(0),"00");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("MMr").get(0),"02");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("SSr").get(0),"00");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("MSECr").get(0),"000");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("Tolerancer").get(0),"0");
		
	    Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
	    
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
        + File.separator + "StreamsForQualityChecks"
        + File.separator + "InternallyGenerated"
        + File.separator + "VideoQualityChecks"
        + File.separator + "FreezeFrameStreams"
        + File.separator + "CustomerStreams"
        + File.separator + "AMV-HOME317-010.m2v";

	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0385");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		 RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");			
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("VR_A_0385ReportTemplate");	
		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0384ReportTemplate");
		
		// UI 
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		VerificationReport.accessVerificationReport().openVRInNewWindow("AMV-HOME317-010.m2v");
		
		int ContentLayoutExist = SuiteUtility.accessSuiteUtility().getDivTitle("Content Layout");
		TLM.accessTLM().addReport("Validation VR_A_386: UI Content Layout should not visible if Report Template Content Layout  is unchecked  ", 1, "EQ", ContentLayoutExist, 0);
		
		Map<String, List<Map<String, String>>> contentLayout = RMLParser.accessRMLParser().parseContentLayout(rml_filename);
		
		System.out.println(contentLayout);

		 TLM.accessTLM().addReport( "Validation VR_A_385: Content Layout should not be visible when using Detailed Report",1,"EQ", contentLayout.isEmpty() ? 1 : 0,1);

        
      
        String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        
        
        
        RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
        
        contentLayout = RMLParser.accessRMLParser().parseContentLayout(rml_filename);
		
		System.out.println(contentLayout);

        TLM.accessTLM().addReport( "Validation VR_A_385: Content Layout should be visible when using Detailed Report",1,"EQ", !contentLayout.isEmpty() ? 1 : 0,1);

	    
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0385, VR_A_0385 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0385", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0385ReportTemplate", null);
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
