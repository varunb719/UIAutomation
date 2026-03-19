package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0091 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Timeline is not shown in Profiler report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0091");
	}

	public VR_C_0091(Browser browser) {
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
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0091.", 1);	
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "2232.mxf";		
		RestApiCaller.accessRestApiCaller().createProfiles(Path, null);
		
		Profiler.accessProfiler().waitForTaskFinished();
		Navigator.navigateTo("Profiles");
		Map<String, ArrayList<String>> window = VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
		Browser.getBrowserInstance().delay(2);

		WebElement Timeline = SuiteUtility.accessSuiteUtility().getDivElementText("Timeline");
		System.out.println(Timeline.isDisplayed());
		TLM.accessTLM().addReport("[VR | VR_C-0091 ] : Timeline is not showing in VR page.....", 1, "EQ",Timeline.isDisplayed() ? 1 : 0 , 0);
	
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Profile", "Baton Default Report");
		
		 Map<String, Map<String, List<String>>> templateParseData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
			System.out.println("Template Page Data : ");
	        System.out.println(templateParseData);
	        System.out.println();
	        
	        Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
	        System.out.println("Cover Page Data : ");
	        System.out.println(data1);
	        System.out.println();
	        Map<String, List<String>> toc =
	                RMLParser.accessRMLParser().getTableOfContents(rml_filename);

	        boolean errorTimelineInPdf =  toc.keySet().stream().anyMatch(k -> k.contains("Error Timeline"));

	        TLM.accessTLM().addReport( "'Error Timeline' must NOT exist in PDF",1,"EQ", errorTimelineInPdf ? 1 : 0,   0   );

	        Map<String, List<String>> data2 = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
	        System.out.println(" Table of Content :");
	        System.out.println(data2);
	        
	        
	        Map<Integer, Map<String, String>> data3 = RMLParser.accessRMLParser().parseContentHierarchy(rml_filename);
	        System.out.println("Parse content Hirarchy : ");
	        System.out.println(data3);

	        Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
	        System.out.println("Verification Summary : ");
	        System.out.println(data);
	        
	        Map<String, List<Map<String, String>>> cReport = RMLParser.accessRMLParser().parseCompactReport(rml_filename);
	        System.out.println("Conmpact Report : ");
	        System.out.println(cReport);	        
	        
	        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
	        System.out.println("Content Details : ");
	        System.out.println(contentDetails);
	    	RestApiCaller.accessRestApiCaller().getProfiledFileReportOfGivenFile(Path, "xls");	
			String xmlFolder = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
			String excelPath = xmlFolder + File.separator + new File(Path).getName() + ".xls";
			Map<String, Map<Integer, List<Object>>> xlsDataMap =   SuiteUtility.accessSuiteUtility().readExcelAsMap(excelPath);
			System.out.println(xlsDataMap);
			System.out.println();
			boolean errorTimelineSheetPresent =    xlsDataMap.keySet().stream().anyMatch(sheet -> sheet.equalsIgnoreCase("Error Timeline"));

			TLM.accessTLM().addReport( "'Error Timeline' sheet must NOT exist in Excel", 1,  "EQ",errorTimelineSheetPresent ? 1 : 0, 0);

	        
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("AudioQualityChecks", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0091", null);
			String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "2232.mxf";
			RestApiCaller.accessRestApiCaller().deleteGivenProfile(Path, null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
