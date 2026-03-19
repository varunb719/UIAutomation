package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG150 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify End of Report not coming if Flashiness report selected.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG150");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG150(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG150.", 1);
		
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "POS_GUI_AG150", "copy", null);			
		ReportTemplates.accessReportTemplates().openReportTemplate("POS_GUI_AG150");		
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);		
		Browser.getBrowserInstance().delay(5);		
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "PSE Video Flash Report", "CheckBox", "ON", "Forward");		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);		JSONObject json = new JSONObject();
       
		Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "GXFStreams" + File.separator + "Profile.gxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "All_LogsAndChecksEnabled_Testplan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("POS_GUI_AG150");
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");		
		String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
		TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG150 | 4 ] : PDF -- PDF File exists",
		            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
		   
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(FolderName+File.separator+"Profile.gxf.pdf");		
		
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_AG150 ] :At bottom of last page , \"End of Report\" should not be mentioned.",
				1, "EQ", pdfData.get("text").contains("End of Report") ? 1 : 0, 0);


		
        
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG150 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG150", null);	
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
