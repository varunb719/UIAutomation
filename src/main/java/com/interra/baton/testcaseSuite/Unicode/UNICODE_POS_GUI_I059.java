package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_I059 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	TreeMap<String, String> map;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<'Verify that Baton shows relevant information in the file preview tab if user schedule any stream from ftp content location for Unicode>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_I059");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_I059(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM()
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_I059 ..... ", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan With all check enable");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan With all check enable", "뮻호뮻호I059", "OK");
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if (toaster != null && toaster.contains("Test Plan 뮻호뮻호I059 already exists")) {
			SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Copy Test Plan");
		}

		/** Now Schedule File **/
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/UniCodeMP3/¥«¹«§.mxf";
		Folders.accessFolders().scheduleTask(path, "뮻호뮻호I059", "High");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(4);
		int flag = 0;
		TreeMap<String, TreeMap<String, String>> map = new TreeMap<String, TreeMap<String, String>>();
		map = MonitorTask.accessMonitorTask().getReportPreviewInfo("¥«¹«§.mxf", "File Info");
		System.out.println("MAP FIRST VAL" + map);
		System.out.println(map.get("File Info").get("File Format"));
		System.out.println(map.get("File Info").get("File Name:"));
		System.out.println(map.get("File Info").get("File Size"));
		if (map.get("File Info").get("File Format").equals("MPEG Audio")
				&& map.get("File Info").get("File Name:").equals(path)
				&& map.get("File Info").get("File Size").replace(",", "").equals("5.87 MB (6156374 bytes)")) {
			flag += 1;
		}
		map.clear();
		map = MonitorTask.accessMonitorTask().getReportPreviewInfo("¥«¹«§.mxf", "Task Information");
		System.out.println("MAP VALUES" + map);
		System.out.println(map.get("Task Information").get("Priority"));
		System.out.println(map.get("Task Information").get("Test Plan"));
		if (map.get("Task Information").get("Priority").equals("High")
				&& map.get("Task Information").get("Test Plan").equals("뮻호뮻호I059   Level: 3 (Full Decoding)")) {
			flag += 1;
		}
		TreeMap<String, Multimap<String, TreeMap<String, String>>> map1 = new TreeMap<String, Multimap<String, TreeMap<String, String>>>();
		map1 = MonitorTask.accessMonitorTask().getReportPreviewInfo("¥«¹«§.mxf");
		System.out.println("The Value under the File Structure is   " + map1);
		if (!map1.isEmpty()) {
			flag += 1;
		}
		TLM.accessTLM().addReport(
				"[ REPORT | SCHEDULER ] :  Baton shows relevant information in the file preview tab if user schedule any stream from ftp content location.",
				1, "EQ", flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_I059 ..... ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("뮻호뮻호I059", token);

	}

}
