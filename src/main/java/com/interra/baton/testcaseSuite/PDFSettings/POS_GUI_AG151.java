package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class POS_GUI_AG151 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF report shows stream name and testplan name ,company name in unicode characters");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG151");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG151(Browser browser) {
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
		
			TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG151.", 1);
			String basePath = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
			String Path = basePath + File.separator + "ÚªÝªÔªãªÔ" + File.separator + "ÚªÝªÔªãªÔ.mxf";	
			Testplan.accessTestplan().importTestplan("All_LogsAndChecksEnabled_Testplan.xml");
			Testplan.accessTestplan().copyTestPlanUsingAPI("All_LogsAndChecksEnabled_Testplan", "ÚªÝªÔªãªÔ");
			
			RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "POS_GUI_AG151", "copy", null);			
			ReportTemplates.accessReportTemplates().openReportTemplate("POS_GUI_AG151");		
			WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
			TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........",1,"EQ",
					WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);		
			Browser.getBrowserInstance().delay(5);		
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "PSE Video Flash Report", "CheckBox", "ON", "Forward");		
			wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
			TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........",1,"EQ",
					WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);		JSONObject json = new JSONObject();		
					
			String UnicodeChar  = "ÚªÝªÔªãªÔ";
			RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", UnicodeChar, "");
			
			HashMap<String, String> taskMap = new HashMap<>();
			taskMap.put("media_file", Path);
			taskMap.put("priority", "Normal");
			taskMap.put("test_plan", "ÚªÝªÔªãªÔ");
			taskMap.put("needed_cores", "2");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
			MonitorTask.accessMonitorTask().waitForTaskFinished();
			File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Baton Default Report");
			
			Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
			System.out.println("Cover Page Data : ");
			System.out.println(data1);
			
			JSONObject jo = new JSONObject(data1);
			String jsonString = jo.toString();
			String CompanyName  = ParseObject.getKeyValueFromJson(jsonString, "Company Name");		        
		    TLM.accessTLM().addReport( "Unicode Company Name Validation in cover page: '" + CompanyName + "'",1, "EQ",  CompanyName.contains(UnicodeChar) ? 1 : 0,1 ); 
		      
		    String FileName  = ParseObject.getKeyValueFromJson(jsonString, "File Name");		        
		    TLM.accessTLM().addReport( "Unicode FileName  Validation in cover page: '" + FileName + "'",1, "EQ",  FileName.contains(UnicodeChar) ? 1 : 0,1 ); 
		     
		    String Testplan  = ParseObject.getKeyValueFromJson(jsonString, "Testplan");		        
		    TLM.accessTLM().addReport( "Unicode Testplan Name Validation in cover page: '" + FileName + "'",1, "EQ",  FileName.contains(UnicodeChar) ? 1 : 0,1 ); 
		     
			Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
			System.out.println("Verification Summary : ");
			System.out.println(data);
			
			jo = new JSONObject(data);
			jsonString = jo.toString();
			String ContentFullPath  = ParseObject.getKeyValueFromJson(jsonString, "Content Full Path");		        
		    TLM.accessTLM().addReport( "Unicode ContentFullPath  Validation in verification summary page: '" + ContentFullPath + "'",1, "EQ",  ContentFullPath.contains(UnicodeChar) ? 1 : 0,1 ); 
		      
		    String ContentVerified  = ParseObject.getKeyValueFromJson(jsonString, "Content Verified");		        
		    TLM.accessTLM().addReport( "Unicode FileName  Validation in verification summary page: '" + ContentVerified + "'",1, "EQ",  ContentVerified.contains(UnicodeChar) ? 1 : 0,1 ); 
		     
		    String TestPlanUsed  = ParseObject.getKeyValueFromJson(jsonString, "Test Plan Used");		        
		    TLM.accessTLM().addReport( "Unicode Testplan Name Validation in verification summary page: '" + TestPlanUsed + "'",1, "EQ",  TestPlanUsed.contains(UnicodeChar) ? 1 : 0,1 ); 
		           
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG151 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ÚªÝªÔªãªÔ", null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
