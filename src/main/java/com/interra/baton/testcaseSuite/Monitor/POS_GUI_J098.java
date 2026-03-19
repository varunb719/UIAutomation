package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J098 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the correct values are displayed for newly added fields – Priority"
				+ "Verify that the correct values is displayed for newly added fields – checker"
				+ "Verify that the following new fields get added in PDF verification report."
				+ "Verify that the correct values are displayed for newly added fields – Progress");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J098, POS_GUI_J099, POS_GUI_J097, POS_GUI_J102");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J098(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J098, POS_GUI_J099", 1);

		String mediaFilePath =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", mediaFilePath);
        taskMap.put("priority", "Low");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		Object id = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		System.out.println("ID is >>> " + id);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
        
		String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(mediaFilePath).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Detailed Report");
	
		System.out.println(rml_filename.getAbsolutePath());
		
		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		System.out.println("Verification Summary : ");
		System.out.println(data);
		
		
		String priority  = data.get("Priority");
		System.out.println("Priority is :: "+ priority);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : The expected Low Priority is available in PDF.", 1, "EQ", priority.equals("Low")?1:0, 1 );
		
		
		String checker  = data.get("Checker");
		String status  = data.get("Status");
		String progress  = data.get("Progress");
		String qc_Duration  = data.get("QC Duration");
		System.out.println("Checker is :: "+ checker);
		String checkerIp = SuiteUtility.accessSuiteUtility().getSystemIP();
		
		
		this.objBrowser.objTLM.addReport("[ Testcase] : The expected Low Priority is available in PDF.", 1, "EQ", checker.equals(checkerIp+"@9000")?1:0, 1 );
		this.objBrowser.objTLM.addReport("[ Testcase] : The expected Status field is available with Correct value in the PDF report.", 1, "EQ", status.equals("Finished")?1:0, 1 );
		this.objBrowser.objTLM.addReport("[ Testcase] : The expected Progress field is available with Correct value in the PDF report.", 1, "EQ", progress.equals("100%")?1:0, 1 );
		this.objBrowser.objTLM.addReport("[ Testcase] : The expected QC Duration field is available with Correct value in the PDF report.", 1, "EQ", qc_Duration.contains("Seconds")?1:0, 1 );
		
		
		Map<String, String> data_coverPage = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
		System.out.println("Cover Page Data is : " + data_coverPage);
		System.out.println(data_coverPage);
		
		String started_at = data_coverPage.get("Started At");
		String completed_at = data_coverPage.get("Completed At");
		
		
		this.objBrowser.objTLM.addReport("[ Testcase] : The expected Started At String is available at the Cover Page in the PDF report.", 1, "EQ", isValidDateTime(started_at)?1:0, 1 );
		this.objBrowser.objTLM.addReport("[ Testcase] : The expected Started At String is available at the Cover Page in the PDF report.", 1, "EQ", isValidDateTime(completed_at)?1:0, 1 );
		
		mediaFilePath =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/10 minutes.mxf";
		taskMap = new HashMap<>();
		taskMap.put("media_file", mediaFilePath);
        taskMap.put("priority", "High");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		id = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		System.out.println("ID is >>> " + id);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
        
		pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(mediaFilePath).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Detailed Report");
	
		System.out.println(rml_filename.getAbsolutePath());
		
		data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		System.out.println("Verification Summary : ");
		System.out.println(data);
		
		
		priority  = data.get("Priority");
		System.out.println("Priority is :: "+ priority);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : The expected High Priority is available in PDF.", 1, "EQ", priority.equals("High")?1:0, 1 );
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT");
		
		
		mediaFilePath =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/example.mxf";
		taskMap = new HashMap<>();
		taskMap.put("media_file", mediaFilePath);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		id = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		System.out.println("ID is >>> " + id);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
        
		pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(mediaFilePath).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Detailed Report");
	
		System.out.println(rml_filename.getAbsolutePath());
		
		data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
		System.out.println("Verification Summary : ");
		System.out.println(data);
		
		
		priority  = data.get("Priority");
		System.out.println("Priority is :: "+ priority);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : The expected Normal Priority is available in PDF.", 1, "EQ", priority.equals("Normal")?1:0, 1 );
	}
	
	private boolean isValidDateTime(String dateTime) {
		DateTimeFormatter formatter = DateTimeFormatter
	            .ofPattern("dd MMMM yyyy, hh:mm:ss a", Locale.ENGLISH)
	            .withResolverStyle(ResolverStyle.SMART);

	    try {
	        LocalDateTime.parse(dateTime, formatter);
	        return true;
	    } catch (DateTimeParseException e) {
	        return false;
	    }
    }
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J098", 1);
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
