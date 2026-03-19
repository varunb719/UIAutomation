package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.google.api.client.json.webtoken.JsonWebSignature.Parser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0045 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the PDF report in VR shows test plan name properly if the name of the test plan is in unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0045");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0045(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0045.", 1);
		String TPNameJapanese  = "こんにちは";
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
			DescriptionValues.put("Name:", TPNameJapanese);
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
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in create  test plan. ", 1);
		}
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MXFStreams"+ File.separator+"10 minutes.mxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", TPNameJapanese);
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Baton Default Report");
		       
        
        Map<String, Map<String, List<String>>> templateParseData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
		System.out.println("Template Page Data : ");
        System.out.println(templateParseData);
        				
     
        Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        System.out.println("Cover Page Data : ");
        System.out.println(data1);
        JSONObject jo = new JSONObject(data1);
        String jsonString = jo.toString();
        
        String TPName  = ParseObject.getKeyValueFromJson(jsonString, "Testplan");

        // Decode numeric unicode entities-RML showing unicode character soneedtodecode
        String decodedTPName = decodeRMLUnicodeEntities(TPName);

	     TLM.accessTLM().addReport(
	             "TPNameJapanese Name Validation: '" + decodedTPName + "'",
	             1,
	             "EQ",
	             decodedTPName.contains(TPNameJapanese) ? 1 : 0,
	             1
	     );

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0045 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);			
			RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String TPNameJapanese  = "こんにちは";
	        RestApiCaller.accessRestApiCaller().deletePerticularTestplan(TPNameJapanese, "");
			} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public static String decodeRMLUnicodeEntities(String input) {
	    if (input == null) return null;

	    StringBuilder result = new StringBuilder();
	    int i = 0;
	    while (i < input.length()) {
	        if (input.charAt(i) == '&' && input.startsWith("&#", i)) {
	            int semicolon = input.indexOf(';', i);
	            if (semicolon > i) {
	                String num = input.substring(i + 2, semicolon);
	                try {
	                    int codePoint = Integer.parseInt(num);
	                    result.append((char) codePoint);
	                    i = semicolon + 1;
	                    continue;
	                } catch (NumberFormatException e) { }
	            }
	        }
	        result.append(input.charAt(i));
	        i++;
	    }
	    return result.toString();
	}

	
}
