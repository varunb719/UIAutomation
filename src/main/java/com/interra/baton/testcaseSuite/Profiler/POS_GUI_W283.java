package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W283 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that a stream having apple pro res essence is not reported as “quick time video” in Baton's report on profile.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W283");
	}

	public POS_GUI_W283 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W283.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String mediaFilePath = Path + File.separator + "MOV/VisionGlobale/ProRes_cadence.mov";
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(mediaFilePath,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Profile", "Baton Default Report");
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		int flag = 0;
		System.out.println(tableOfContents);
		for (String key : tableOfContents.keySet()) {
			System.out.println(key);
			if(key.contains("Apple ProRes 422 HQ Video"))
				flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S592 ] : PDF is showing [ Apple ProRes 422 HQ Video (].....", 1, "EQ",flag, 1);
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility()
				.readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		
		System.out.println(xlsDataMap);
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S597 ] : XLS is showing  [Apple ProRes 422 HQ Video].....", 1, "EQ",
				xlsDataMap.containsKey("Apple ProRes 422 HQ Video") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W283.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
