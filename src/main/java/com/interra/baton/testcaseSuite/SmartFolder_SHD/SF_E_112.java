package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_112 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check Manual Scheduling in case folder is not registered as smart Folder.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_112");
		attributeMap.put("SVN_REVISION", "94856");
	}

	public SF_E_112(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_112 ..... ",

				1);

		String filePath = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()+"/Baton/Baton Customer/JIRA/Unknown Customer/BTN-14724/EHD~888189E/EHD~888189E_ITAL.WAV";

		
		Folders.accessFolders().scheduleTask(filePath, "AllFormatTestPlan", "Normal");

		
		Browser.getBrowserInstance().delay(5);
		
		ArrayList<String> list = new ArrayList<String>();
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.contains("EHD~888189E_ITAL.WAV")) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The Files has been Scheduled by Smart Folder .......", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File has been Scheduled by Smart Folder ...." + list, 1, "EQ", 0, 1);

		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/** Now Open the VR. **/
		Map<String, ArrayList<String>> windowData = new HashMap<String, ArrayList<String>>();
		windowData = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("EHD~888189E_ITAL.WAV");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if (parent != str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		/** Navigate to Info Section. ***/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> newmap = VerificationReport
				.accessVerificationReport()
				.getVRInfoDataforSingleNode("EHD~888189E_ITAL.WAV", "LPCM Audio");
		if (newmap.get("LPCM Audio").get("Audio Channels").containsKey("1")
				) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audio Channel count 1 is present in info", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audio Channel count 1 is present in info", 1,
					"EQ", 1, 0);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_112 ..... ", 1);

		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {

		}
	}

}
