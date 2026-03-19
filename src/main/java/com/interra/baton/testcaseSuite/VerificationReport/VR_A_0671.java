package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0671 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that file size is reported in bvr report for HLS incase log for file size is disabled"
				+ "Verify that file size is reported in bvr report for HLS incase log for file size is enabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0671,VR_A_0672"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0671(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0671, VR_A_0672.",1);
		 try {
			 
			Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0671");
			String actionName = "enable_logging_all_features";
			RestApiCaller.accessRestApiCaller().performActionOfSelectedTestplan("VR_A_0671", actionName, null);


			String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "PlayListStreams" + File.separator + "TS" + File.separator + "HLS" + File.separator + "SaltTrailer" + 
			File.separator+"Salt_Apple1" + File.separator +  "Salt_Apple1.m3u8";
			HashMap<String, String> taskMap = new HashMap<>();
			taskMap.put("media_file", Path);
			taskMap.put("priority", "Normal");
			taskMap.put("test_plan", "VR_A_0671");
			taskMap.put("needed_cores", "2");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
			
			MonitorTask.accessMonitorTask().waitForTaskFinished();			
			
	    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "BVR");
	    	File bvrFile = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".bvr");

	    	boolean fileSizeExists = false;

	    	if (bvrFile.exists()) {
	    	    org.jsoup.nodes.Document doc = org.jsoup.Jsoup.parse(bvrFile, "UTF-8", "", org.jsoup.parser.Parser.xmlParser());
	    	    fileSizeExists = !doc.select("info field[name=FileSize][internal=yes]").isEmpty();
	    	}

	    	TLM.accessTLM().addReport( "Validation | BVR | FileSize field exists in info section", 1, "EQ",fileSizeExists ? 1 : 0, 1	);

	    	actionName = "disable_logging_all_features";
			RestApiCaller.accessRestApiCaller().performActionOfSelectedTestplan("VR_A_0671", actionName, null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			
			taskMap.put("media_file", Path);
			taskMap.put("priority", "Normal");
			taskMap.put("test_plan", "VR_A_0671");
			taskMap.put("needed_cores", "2");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
			
			MonitorTask.accessMonitorTask().waitForTaskFinished();			
			
	    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "BVR");
	    	bvrFile = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".bvr");

	    	if (bvrFile.exists()) {
	    	    org.jsoup.nodes.Document doc = org.jsoup.Jsoup.parse(bvrFile, "UTF-8", "", org.jsoup.parser.Parser.xmlParser());
	    	    fileSizeExists = !doc.select("info field[name=FileSize][internal=yes]").isEmpty();
	    	}

	    	TLM.accessTLM().addReport( "Validation | BVR | VR_A_672 |  FileSize field should not exists in info section", 1, "EQ",fileSizeExists ? 1 : 0, 1	);
	        
		 } catch (Exception e) {
             TLM.accessTLM().addReport("FAIL: Exception during execution — " + e.getMessage(), 0, "EQ", 0, 1);
             e.printStackTrace();
         }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0671 , VR_A_0672.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0671", null);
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
