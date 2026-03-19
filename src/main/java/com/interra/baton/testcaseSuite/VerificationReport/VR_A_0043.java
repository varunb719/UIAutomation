package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.google.api.client.json.webtoken.JsonWebSignature.Parser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0043 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the PDF report in VR shows unicode character properly for Company name and Footer Text.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0043");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0043(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0043.", 1);

		String CompanyNameJapanese  = "コンニチハ"; 
		JSONObject json = new JSONObject();
		json.put("footer_text", "こんにちは"); 
		String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("Baton Default Report", json);

		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
		
        // Company Name added codepending -- Baton system setting update api -saurabh working 
        RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", CompanyNameJapanese, "");
        
		System.out.println("Response: " + response);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MXFStreams"+ File.separator+"10 minutes.mxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Baton Default Report");
		       
        
        Map<String, Map<String, List<String>>> templateParseData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
		System.out.println("Template Page Data : ");
        System.out.println(templateParseData);
        				
        boolean footerOK = validateFooterInPages(templateParseData,"こんにちは");
        
        Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        System.out.println("Cover Page Data : ");
        System.out.println(data1);
        JSONObject jo = new JSONObject(data1);
        String jsonString = jo.toString();
        
        String CompanyName  = ParseObject.getKeyValueFromJson(jsonString, "Company Name");
        
        TLM.accessTLM().addReport( "Company Name Validation: '" + CompanyName + "'",1, "EQ",  CompanyName.contains(CompanyNameJapanese) ? 1 : 0,1 ); 
        
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0043 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			JSONObject json = new JSONObject();
			json.put("footer_text", "");
			String response = RestApiCaller.accessRestApiCaller().updateReportTemplate("Baton Default Report", json);
			RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
			} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public boolean validateFooterInPages(
	        Map<String, Map<String, List<String>>> pageData,
	        String footerText
	) {

	    boolean overallStatus = true;

	    try {
	        for (Map.Entry<String, Map<String, List<String>>> entry : pageData.entrySet()) {
	            String pageName = entry.getKey();
	            // Skip cover page
	            if (pageName.equalsIgnoreCase("coverPage")) {
	                TLM.accessTLM().addReport(
	                        "Skipping footer validation for: " + pageName,
	                        1
	                );
	                continue;
	            }

	            Map<String, List<String>> section = entry.getValue();
	            List<String> drawStrings = section.get("drawStrings");

	            boolean containsFooter = false;

	            if (drawStrings != null) {
	                for (String s : drawStrings) {
	                    if (s != null && s.contains(footerText)) {
	                        containsFooter = true;
	                        break;
	                    }
	                }
	            }

	            TLM.accessTLM().addReport( "Footer Validation: Page [" + pageName + "] contains footer '" + footerText + "'",1, "EQ",containsFooter ? 1 : 0,1 );

	            if (!containsFooter) {
	                overallStatus = false;
	            }
	        }
	    } catch (Exception e) {
	        TLM.accessTLM().addReport("[ERROR] validateFooterInPages(): " + e.getMessage(), 1);
	        return false;
	    }

	    return overallStatus;
	}

}
