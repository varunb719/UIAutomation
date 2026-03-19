package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG169 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Information about \"Text , Ancilliary Data , Closed Caption\" nodes should be in \"Compact Report\"");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG169");
	}

	public POS_GUI_AG169(Browser browser) {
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
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG169.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams" + 
		File.separator + "Fox"   + File.separator + "afd_cc_test_30s.gxf"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
		
		try {
			MonitorTask.accessMonitorTask().waitForTaskFinished();
		} catch (Exception e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<Integer, Map<String, String>> data3 = RMLParser.accessRMLParser().parseContentHierarchy(rml_filename);
		 
		System.out.println(data3);
		Map<String, List<Map<String, String>>> cReport = RMLParser.accessRMLParser().parseCompactReport(rml_filename);
	    System.out.println("Conmpact Report : ");
	    System.out.println(cReport);	       
	    boolean textNode = cReport.containsKey("Text");
	    boolean textCols = false;
	    if (textNode) {
	        for (Map<String, String> row : cReport.get("Text")) {
	            if (row.containsKey("Ancilliary Data (ANC Track) (ID=3)") &&
	                row.containsKey("Closed Caption [Ancilliary Data (ANC Track) (ID=3) Closed Caption (ID=1)]")) {
	                textCols = true;
	                break;
	            }
	        }
	    }

	    TLM.accessTLM().addReport("[AG169] Text node exists in Compact Report", 1, "EQ", textNode ? 1 : 0, 1);

	    TLM.accessTLM().addReport( "[AG169] ANC & Closed Caption columns exist in Text section",  1, "EQ", textCols ? 1 : 0, 1);


	        
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG169", null);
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
