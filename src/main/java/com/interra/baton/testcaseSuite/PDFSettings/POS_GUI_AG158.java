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

public class POS_GUI_AG158 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF report is getting opened properly for Profiled streams..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG158, POS_GUI_AG082");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG158(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * Summary for POS_GUI_AG158, POS_GUI_AG082 both tc are same . in POS_GUI_082 - extra valdiations were added , so merge with this - Compatc report related information 
	 * and nodes exist in stream . So added thispart here . Report statisctical not applicable for Profile stream - as discussed with Hardeep
	 * Remove Report Statistical Report from sheet and testlink  
	 * @throws XmlRpcException *
	 ************************/
	
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG158.", 1);
				
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "2232.mxf";		
		RestApiCaller.accessRestApiCaller().createProfiles(Path, null);
		
		Profiler.accessProfiler().waitForTaskFinished();
		Navigator.navigateTo("Profiles");
		Map<String, ArrayList<String>> window = VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Profile", "Baton Default Report");
		
		
		Map<String, Map<String, List<String>>> templateParseData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
		TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG158 ] : Template data exists in Profile PDF ",
	            1, "EQ", (templateParseData != null && !templateParseData.isEmpty()) ? 1 : 0, 1);
        
        Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG158 ] : Cover Page exists in Profile PDF",
	            1, "EQ",  (data1 != null && !data1.isEmpty()) ? 1 : 0, 1);
        
        Map<String, List<String>> data2 = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
        TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG158 ] : Table of Content exists in Profile PDF",
	            1, "EQ",  (data2 != null && !data2.isEmpty()) ? 1 : 0, 1);
        
        
        Map<Integer, Map<String, String>> data3 = RMLParser.accessRMLParser().parseContentHierarchy(rml_filename);
        TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG158 ] : Conent Heirarchy exists in Profile PDF",
	            1, "EQ",  (data3 != null && !data3.isEmpty()) ? 1 : 0, 1);

        Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG158 ] :Verification Summary exists in Profile PDF",
	            1, "EQ",  (data != null && !data.isEmpty()) ? 1 : 0, 1);
       
        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AG158  ] : contentDetails exists in Profile PDF",
	            1, "EQ",  (contentDetails != null && !contentDetails.isEmpty()) ? 1 : 0, 1);
        
        System.out.println(contentDetails);
        System.out.println();
        System.out.println(data3);
        boolean mxf = contentDetails.keySet().stream().anyMatch(k -> k.contains("Container - MXF") && k.contains("__Information"));
        boolean video = contentDetails.keySet().stream().anyMatch(k -> k.contains("H264 Video") && k.contains("__Information"));
        boolean audio = contentDetails.keySet().stream().anyMatch(k -> k.contains("AIFF Audio") && k.contains("__Information"));

        TLM.accessTLM().addReport("[AG158] MXF Information exists", 1, "EQ", mxf ? 1 : 0, 1);
        TLM.accessTLM().addReport("[AG158] H264 Information exists", 1, "EQ", video ? 1 : 0, 1);
        TLM.accessTLM().addReport("[AG158] AIFF Information exists", 1, "EQ", audio ? 1 : 0, 1);

        TLM.accessTLM().addReport("[AG158] MXF, H264, AIFF nodes exist",
        		1, "EQ",
        		(data3 != null && data3.size() == 3
        		 && data3.values().stream().anyMatch(m -> "MXF".equals(m.get("Format")))
        		 && data3.values().stream().anyMatch(m -> m.get("Format").contains("H264"))
        		 && data3.values().stream().anyMatch(m -> m.get("Format").contains("AIFF"))) ? 1 : 0,
        		1);


	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG158, POS_GUI_AG082 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_AG158", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG158", null);	
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

}
