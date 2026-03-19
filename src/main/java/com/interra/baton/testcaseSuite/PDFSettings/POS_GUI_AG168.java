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

public class POS_GUI_AG168 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that program nodes are shown properly in Compact Report template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG168");
	}

	public POS_GUI_AG168(Browser browser) {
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
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG168.", 1);

		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "DolbyE" + 
		File.separator + "Loudness Issue"   + File.separator + "Test 1 Dolby.mov"   ;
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
	        
	    boolean audioNode = cReport.containsKey("Audio");

	    boolean programCols = false;
	    boolean statusCol = false;
	    boolean dolbyCol = false;

	    if (audioNode) {
	        for (Map<String, String> row : cReport.get("Audio")) {
	        	System.out.println("ROW =  " + row);
	            if (row.containsKey("Program [DolbyE Audio (ID=2) (ID=1)]") &&
	                row.containsKey("Program [DolbyE Audio (ID=2) (ID=2)]")) {
	                programCols = true;
	            }
	            if (row.containsKey("Status")) {
	                statusCol = true;
	            }
	            if (row.containsKey("DolbyE Audio (ID=2)")) {
	                dolbyCol = true;
	            }
	            if (programCols && statusCol && dolbyCol) break;
	        }
	    }	 

	    TLM.accessTLM().addReport(  "[AG168] Audio node exists in Compact Report",  1, "EQ", audioNode ? 1 : 0, 1);
	    TLM.accessTLM().addReport("[AG168] Program columns exist in Audio section", 1, "EQ", programCols ? 1 : 0, 1);
	    TLM.accessTLM().addReport( "[AG168] Status column exists in Audio section", 1, "EQ", statusCol ? 1 : 0, 1);
	    TLM.accessTLM().addReport( "[AG168] DolbyE Audio (ID=2) column exists in Audio section",1, "EQ", dolbyCol ? 1 : 0, 1);	        
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
			TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Clean state initiated for POS_GUI_AG168.", 1);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_AG168", null);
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
