package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_724 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the option for profile is present in Global setting default pre QC actions, also verify that it is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_724");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_724(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_724..... ",

				1);

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_724");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String passlocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_724_copy");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(passlocation);

		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		SuiteUtility.accessSuiteUtility().filecopy(filePath
				+ "/BatonQA/BatonTestingSetup/BatonQA/IBC-2019/Baton/streams/BCC/Streams/Loudness/itu_loudness.mov",
				path);

		String SF_ID = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_F_054", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SF_ID == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "content_type", "is_in", "MXF" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("qc", new String[] { "QuickTime MP4 Test Plan", "normal", "", "" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SF_ID, "Pre QC", null);

		Navigator.navigateTo("Global Settings");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addPreDefaultButton");

		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();

		String xpath = "//option[text()='Profile']";
		WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

		WebUtility.accessWebUtility().selectPopupFormButton(elem, "saveBtn");

		JSONArray sfIds = new JSONArray();
		sfIds.put(SF_ID);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, null);
		
		
//		Browser.getBrowserInstance().delay(60);
		ArrayList<String> list = new ArrayList<String>();
		list = (ArrayList<String>) (ArrayList<String>) Profiler.accessProfiler().getAllProfileWithIncreasedTimeLimit();
		list.remove(0);
		if (list.size() == 1 && list.contains("itu_loudness.mov")) {
			this.objBrowser.objTLM.addReport("[Smart Folder] :MESS :Profile action is working fine for Pre QC filters defined in Global Settings.", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport("[Smart Folder] :MESS :Profile action is working fine for Pre QC filters defined in Global Settings." + list, 1, "EQ", 0, 1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_724..... ", 1);

		Navigator.navigateTo("Global Settings");

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("removePreDefaultButton");

		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		try {
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_724"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_724_copy"));
	}
}
