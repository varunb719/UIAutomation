package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0762 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","To verify that when user selects the check box \"schedule by\" then user is able to view the name of scheduler"
				+ "Enterprise:To verify that user is not able to view the name of scheduler when user uncheck the check box \"schedule by\""
				);
		attributeMap.put("JIRA_ID", "BTN-34684");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0762,VR_A_0763");
		attributeMap.put("SVN_REVISION","None");
		
	}
	public VR_A_0762 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0762,VR_A_0763", 1);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0762_ReportTemplate", "copy", null);
		
		JSONObject changeMap = new JSONObject();
		JSONObject innerMap = new JSONObject();
		innerMap.put("Scheduled By", true);
		changeMap.put("cover_page_sections", innerMap);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_A_0762", changeMap);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"GXFStreams"+ File.separator+"dv.gxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "General eXchange Format (GXF) Test Plan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		RestApiCaller.accessRestApiCaller().configureReportDisplay("VR_A_0762_ReportTemplate");
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "VR_A_0762_ReportTemplate");		
				        
	    Map<String, String> data = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        System.out.println("Cover Page Data : ");
        System.out.println(data);
        System.out.println();
		
		
		boolean ScheduledWithPDF_RML  = data.containsKey("Scheduled By");
		TLM.accessTLM().addReport(" [ VerificationReport | Testcase | VR_A_0762  ] :PDF -- schedule by  option visible in PDF.",1,"EQ",ScheduledWithPDF_RML==true ? 1:0, 1);
			    
		
		String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		// VR_A_0763
		
		innerMap.put("Scheduled By", false);
		changeMap.put("cover_page_sections", innerMap);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("VR_A_0762_ReportTemplate", changeMap);
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Baton Default Report");		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("VR_A_0762_ReportTemplate");
	    rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "VR_A_0762_ReportTemplate");		
        
	    data = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        System.out.println("Cover Page Data : ");
        System.out.println(data);
        System.out.println();
		
		
		ScheduledWithPDF_RML  = data.containsKey("Scheduled By");
		TLM.accessTLM().addReport(" [ VerificationReport | Testcase | VR_A_0763  ] :PDF -- schedule by  option not visible in PDF.",1,"EQ",ScheduledWithPDF_RML == true ? 1:0, 0);
			    		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0762,VR_A_0763.",1); 
		try{
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0762_ReportTemplate", null);
			String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		    VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
			}
		catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
}