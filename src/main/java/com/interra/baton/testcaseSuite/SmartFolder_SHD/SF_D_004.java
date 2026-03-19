package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_D_004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> settingsmap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if user disable any check at global setting, then the same should not appears while creating pre-post QC criteria.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_D_004");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public SF_D_004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_D_004..... ",

				1);
		int flag = 0;
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";

		settingsmap = new TreeMap<String, String>();
		settingsmap.put("External Essence", "OFF");

		SmartFolder.accessSmartFolder().ChangeGlobalSettings_SF(settingsmap);

		TreeMap<String, String[]> map = new TreeMap<>();

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "External Essence", "is", "true" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		Browser.getBrowserInstance().setAPIStepMark(004);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();

		for (WebElement elem : popup.findElements(By.tagName("option"))) {
			if (elem.getText().equals("External Essence")) {
				flag = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport(
				" [SmartFolder] : External Essence doesnt found in preQc filter when disabled from Global settings"
						+ " .. ",
				1, "EQ", flag, 0);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();

		innemap.put("Filter Name", new String[] { "PostQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "External Essence", "is", "true" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Delete", new String[] {});
		outermap.put("Perform this action", inneMap2);
		Browser.getBrowserInstance().setAPIStepMark(004);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		flag=0;
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : popup.findElements(By.tagName("option"))) {
			if (elem.getText().equals("External Essence")) {
				flag = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport(
				" [SmartFolder] : External Essence doesnt found in PostQc filter when disabled from Global settings"
						+ " .. ",
				1, "EQ", flag, 0);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_D_004..... ", 1);

		
		settingsmap = new TreeMap<String, String>();
		settingsmap.put("External Essence", "ON");

		SmartFolder.accessSmartFolder().ChangeGlobalSettings_SF(settingsmap);
		

		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}
}
