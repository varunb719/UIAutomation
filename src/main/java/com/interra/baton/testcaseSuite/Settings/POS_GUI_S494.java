package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S494 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that a new keyword “date” is displayed in PDF/XLS/XML and BVR when open report manually in All task/Profile task");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S494");
	}

	public POS_GUI_S494(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S494", 1);
		
		SuiteUtility.accessSuiteUtility().deleteAllfilesOfDir(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
		JSONObject objConfig = new JSONObject();
		objConfig.put("fileNameTemplate", "%FileName%_%FileExt%_%Date%");
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objConfig);
		
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

		String id = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(id);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtility.accessWebUtility().refreshBrowser();
		//getdatetime
		String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

		//clear folder
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		System.out.println(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "JSON Report");
		Browser.getBrowserInstance().delay(10);
		
		File f = new File(path + File.separator + "CSM_MultitaskingKids_mpg"+"_"+today+".json");
		int flag = 0;
		if(f.exists())
			flag ++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in json", 1, "EQ", 1, flag);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S494 ..... ", 1);
		JSONObject objConfig = new JSONObject();
		objConfig.put("fileNameTemplate", "%FileName%_%FileExt%");
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objConfig);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		//clear folder
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Browser.getBrowserInstance().getDownloadFolderPath());
	}
}
