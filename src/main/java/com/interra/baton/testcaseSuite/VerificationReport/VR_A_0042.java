package com.interra.baton.testcaseSuite.VerificationReport;

import io.restassured.response.Response;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0042 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String[]> map1;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton display the green color timestamps for correct thumbnails and red color timestamps for erroneous thumbnails in the PDF report  when stream name is in Unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0042");
	}

	public VR_A_0042(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_A_0042", 1);
		String mpegfile =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +File.separator
				+ "Mpeg2TPTStreams" +File.separator  + "CSM_MultitaskingKids.mpg";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		/** Copy file at shared location. **/
		SuiteUtility.accessSuiteUtility().filecopy(mpegfile,path2); 	
		/** Rename the file in unicode. **/
		File oldFile = new File(path2 + "\\CSM_MultitaskingKids.mpg");
		File newFile = new File(path2 + "\\뮻호뮻호.mpg");

		try {
		    // ensure file exists before rename
		    if (!oldFile.exists()) {
		        throw new Exception("Source file not found in watch folder");
		    }

		    // use NIO move (gives real error)
		    java.nio.file.Files.move(
		            oldFile.toPath(),
		            newFile.toPath(),
		            java.nio.file.StandardCopyOption.REPLACE_EXISTING
		    );

		    System.out.println("Renamed successfully to unicode filename");

		} catch (Exception e) {
		    System.out.println("Rename failed:");
		    e.printStackTrace();   // 👉 shows real reason
		}
		ReportTemplates.accessReportTemplates().ImportReportTemplate("Color_Template", true);
		//String resp = RestApiCaller.accessRestApiCaller().importReportTemplate("Color_Template", true);
		//System.out.println(resp);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
	
		
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", path2+File.separator +"뮻호뮻호.mpg" );
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		       
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(path2+File.separator +"뮻호뮻호.mpg", "Task", "Color_Template");

        List<Map<String, String>> colorInfoList = RMLParser.accessRMLParser().getParaTextAndColor(rml_filename);
        System.out.println(colorInfoList);
        HashMap<String, Integer> colorMatchMap = new HashMap<>();
        for (Map<String, String> m : colorInfoList) {
            if(m.get("text").equals("Warning") && m.get("textColor").equals("#008000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Serious") && m.get("textColor").equals("#0000ff")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Info") && m.get("textColor").equals("#800080")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Fatal") && m.get("textColor").equals("#ff0000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
        }
		TLM.accessTLM().addReport(
				" [ ALERTS | VR_A_0042 ] : Baton would display the green color timestamps for correct thumbnails and red color timestamps for erroneous thumbnails",
				1, "EQ",colorMatchMap.keySet().size() , 4);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : clean initiated for VR_A_0042 ..... ", 1);
		
		try {
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Color_Template", null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1");

		} catch (Exception e) { e.printStackTrace();	}
			
	}
}
