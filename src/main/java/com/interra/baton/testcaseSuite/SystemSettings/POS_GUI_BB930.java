package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.PDFReader;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BB930 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if Setting \"Enable Database Profiling\" is Enabled then profile data of REST API is captured in Silk profile Tool in http://localhost:8080/Baton/silk/ under Resource Section");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB930");
	}

	public POS_GUI_BB930(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB930", 1);
		
		RestApiCaller.accessRestApiCaller().getGivenReportTemplateId("Baton Default Report", null);
//		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"GXFStreams"+ File.separator+"dv.gxf";
//		HashMap<String, String> taskMap = new HashMap<>();
//		taskMap.put("media_file", Path);
//        taskMap.put("priority", "Normal");
//        taskMap.put("test_plan", "General eXchange Format (GXF) Test Plan");
//        taskMap.put("needed_cores", "2");
//		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
//		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path);
//		
//		System.out.println(rml_filename.getAbsolutePath());
//        
//        Map<String, Map<String, List<String>>> templateParseData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
//		System.out.println("Template Page Data : ");
//        System.out.println(templateParseData);
//        System.out.println();
//        
//        Map<String, String> data1 = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
//        System.out.println("Cover Page Data : ");
//        System.out.println(data1);
//        System.out.println();
//        
//        Map<String, List<String>> data2 = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
//        System.out.println(" Table of Content :");
//        System.out.println(data2);
//        
//        
//        Map<Integer, Map<String, String>> data3 = RMLParser.accessRMLParser().parseContentHierarchy(rml_filename);
//        System.out.println("Parse content Hirarchy : ");
//        System.out.println(data3);
//
//        Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
//        System.out.println("Verification Summary : ");
//        System.out.println(data);
//        
//        Map<String, List<Map<String, String>>> cReport = RMLParser.accessRMLParser().parseCompactReport(rml_filename);
//        System.out.println("Conmpact Report : ");
//        System.out.println(cReport);
//        
//        
//        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
//        System.out.println("Content Details : ");
//        System.out.println(contentDetails);
						

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB030", 1);
//		/**Delete All the scheduled Tasks***/
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try {
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
	}
}