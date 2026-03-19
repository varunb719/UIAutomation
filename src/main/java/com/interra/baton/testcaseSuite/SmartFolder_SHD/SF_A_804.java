package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_804 {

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
				"Verify on shared content location: Post QC operation should  happen after 'Eyeball Review' when check for 'Review Required' is enabled - Smart Folder Move operation.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "SF_A_804");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_804(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_804..... ",

				1);

		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "Test Global Test Plan SF_A_804");
		Testplan.accessTestplan().openTestplan("Test Global Test Plan SF_A_804");
		/**
		 * Click on Review Report under Test Plan Settings.
		 */
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		
		WebElement checkbox = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[@id='ReviewRequired']//input[@type='checkbox']"));

		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", checkbox);

		// Click checkbox if not already selected
		if (!checkbox.isSelected()) {
		    checkbox.click();
		}
		
		/**
		 * Click on Save Changes.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser()
				.processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("saveChangesButton")
					&& elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save changes button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Navigator.navigateTo("TASKS");

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_804");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_804_copy");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		String copyreportLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_804_copyReport");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyreportLocation);

		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_804", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[] { "Test Global Test Plan SF_A_804", "normal", "", "" });
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", null);
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		/**
		 * After adDding Post QC Edit The Filter
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { copyreportLocation, "Detailed Report" });
		inneMap5.put("XML", new String[] { copyreportLocation });
		inneMap5.put("XLS", new String[] { copyreportLocation, "Detailed Report" });
		inneMap5.put("BVR", new String[] { copyreportLocation });
		outermap.put("Copy Report", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "POSTQC");

		JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, null);

		Browser.getBrowserInstance().delay(60);
		ArrayList<String> list = new ArrayList<String>();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if (list.size() == 1 && list.contains("Shakira.mp4")) {
			this.objBrowser.objTLM.addReport("MESS :Baton schedule correct files from the Smart Folder. . ..", 1, "EQ",
					1, 1);

		} else {
			this.objBrowser.objTLM.addReport("MESS :Baton schedule correct files from the Smart Folder. .." + list, 1,
					"EQ", 0, 1);

			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		int flag = 0;
		while (count < 10) {

			List<String> originlist = new ArrayList<String>();
			List<String> movelistpass = new ArrayList<String>();
			List<String> copyReportLocation_List = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			movelistpass = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			copyReportLocation_List = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyreportLocation),
					"(.*)", "pattern");
			if (originlist.size() == 1 && movelistpass.size() == 0 && copyReportLocation_List.size() == 0) {
				flag++;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : No Post Action is done if Manual Review is not Performed." + " .. ",
				1, "EQ", flag == 0 ? 1 : 0, 1);

		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		
		 count = 0;
		 flag = 0;
		while (count < 30) {

			List<String> originlist = new ArrayList<String>();
			List<String> movelistpass = new ArrayList<String>();
			List<String> copyReportLocation_List = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			movelistpass = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			copyReportLocation_List = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyreportLocation),
					"(.*)", "pattern");
			if (originlist.size() == 0 && movelistpass.size() == 1 && copyReportLocation_List.size() == 4) {
				flag++;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : Post Action is done after Manual Review is Performed.",
				1, "EQ", flag == 0 ? 1 : 0, 1);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_804..... ", 1);

		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Test Global Test Plan SF_A_804");
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_804"));
		SuiteUtility.accessSuiteUtility()
				.deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_804_copy"));
		SuiteUtility.accessSuiteUtility()
				.deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_804_copyReport"));
	}
}
