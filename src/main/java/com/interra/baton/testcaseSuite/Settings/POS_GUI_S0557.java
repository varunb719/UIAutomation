package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0557 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	LinkedHashMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the profiles are cleaned if user initiates the cleanup manually.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0557");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0557 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0557 ...", 1);

		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		map.put("Start removing tasks when task count is more than (Hard cleanup limit)", "10");
		map.put("Number of tasks to retain (Soft cleanup limit)*", "9");
		Others.accessOthers().taskCleanUp(map);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/AAC/ConformanceBitStreams/aac_m";

		//To profile more than 9 files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams = new Vector();
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Profiles.profileFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get profiled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");
		int count_before = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")) {
				count_before++;
			}
		}
		
		//To initiate cleanup.
		Others.accessOthers().initiateCleanUp("Profile Cleanup");
		
        Profiler.accessProfiler().gotoProfiler();
		
		int count_after = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")) {
				count_after++;
			}
		}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Profiles got cleaned if user initiates the cleanup ... ",
				1, "EQ", (count_after == 9 || count_after < count_before) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0557.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}