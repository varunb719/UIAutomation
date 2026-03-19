package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG119 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that special characters are handled properly in PDF report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG119, POS_GUI_AG121");
	}

	public POS_GUI_AG119(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG119", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		TestplanNew.accessTestplanNew().copyTestplan("ALLTypeSeverityTP", "Testplan!@#$%^&", "okButton");
		/** Schedule file. **/
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"GXFStreams"+File.separator+"Profile.gxf";
		String outPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1"+File.separator+"Stream!@#$%^&.gxf";
		try (InputStream in = new FileInputStream(Path);
			     OutputStream out = new FileOutputStream(outPath)) {
		    in.transferTo(out);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", outPath);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Testplan!@#$%^&");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(outPath, "Task", "Baton Default Report");
		
        Map<String, String> coverPageData = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        String[] Arr =  {"File Name", "Testplan", "Started At", "Completed At", "Timezone", "Scheduled By", "Result", "File Size"};
        for(String check_key : Arr) {
        	TLM.accessTLM().addReport(
    				" [ ALERTS | POS_GUI_AG120 ] : cover Page ["+check_key+"] fields is showing ...",
    				1, "EQ",coverPageData.keySet().contains(check_key)? 1: 0 , 1);
        }
        System.out.println(coverPageData.keySet());
        TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AG119 ] : PDF is showing Result : Failure (File has <no. Of errors> errors, <number of warnings> warnings, <number of info> info)...",
				1, "EQ",coverPageData.get("File Name").equals("Stream!@#$%^&.gxf") ? 1: 0, 1);
        TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AG119 ] : PDF is showing Result : Failure (File has <no. Of errors> errors, <number of warnings> warnings, <number of info> info)...",
				1, "EQ",coverPageData.get("Testplan").equals("Testplan!@#$%^&") ? 1: 0, 1);
        
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG119 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Testplan!@#$%^&", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		String outPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1"+File.separator+"Stream!@#$%^&.gxf";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(outPath);
	}
}
