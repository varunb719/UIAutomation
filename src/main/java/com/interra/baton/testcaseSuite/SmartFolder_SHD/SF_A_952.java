package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_952 {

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
				"Verify  URL added to Baton health page alerts:A smart folder is not accessible: folder page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_952");
		attributeMap.put("SVN_REVISION", "73889");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_A_952(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_952 ..... ",
				1);

		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_952";

		File file = new File(path);
		if (!file.exists()) {
			file.mkdirs();
		}
		else {
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
			file.mkdirs();
		}

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			return;
		}

		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id id " + smartfolderid.get("id"));

		ArrayList<String> list = new ArrayList<String>();
		list.add("J2CVideo");
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		JSONArray ja = new JSONArray();
		ja.add(array);

		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan", "Global Test Plan");

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC_J2C");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		list = new ArrayList<String>();
		list.add("J2CVideo");
		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
		// param1.put("convention", "%FileName%.%FileExt%");
		// param1.put("destination", path);
		action = new JSONObject();
		action.put("params", param1);
		action.put("type", "delete");
		// To add copy report action

		actionarray = new JSONArray();
		actionarray.add(action);
		main = new JSONObject();
		main.put("name", "PostQC_J2CVideo");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());

		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		/*
		 * Now resume watching
		 */

		Vector<Object> v = new Vector<Object>();
		v.add(smartfolderid.get("id"));
		v.add(true);
		try {
			AdminBaton.execute("Planner.SmartFolders.resumeWatchingByID", v);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		Browser.getBrowserInstance().delay(30);
		File filedelete = new File(path);
		filedelete.delete();
		Browser.getBrowserInstance().delay(30);

		ArrayList<String> previousList = new ArrayList<String>();
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		previousList.add(previous);

		Browser.getBrowserInstance().delay(30);
		// Verify the alert
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		int flag = 0;
		String dynamicValue = path.replace("/", "\\");
		String xpath = "//td[contains(text(), '" + dynamicValue + "')]/a";
		int ret = WebUtility.accessWebUtility().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
		this.objBrowser.objTLM.addReport("Able to click on "+ "\'Click Here\'", 1, "EQ", ret, 1);

//		outer: for (String str : list1) {
//			if (str.contains("Unable to scan") && str.contains("SF_A_952")) {
//				flag = 1;
//				List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("Click here");
//				for (WebElement el : elem) {
//					if (el.isDisplayed()) {
//						int ret = WebUtility.accessWebUtility().clickElement(el);
//						this.objBrowser.objTLM.addReport("Able to click on "+ "\'Click Here\'", 1, "EQ", ret, 1);
//						break outer;
//					}
//				}
//
//			}
//		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

//		this.objBrowser.objTLM.addReport(
//				"System Alert is coming when smart folder is made inaccessible by deleting Folder", 1, "EQ", flag, 1);

		// Validate in new window
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}

		flag = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("SF_A_952");

		this.objBrowser.objTLM.addReport(
				"User is redirected to Smart Folder page after clicking on Click Here To rectify link on Baton Healt Page",
				1, "EQ", flag, 1);

		// After All work is done

		if (!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
			objBrowser.getDriverInstance().close();
		// Switch back to original browser (first window)
		objBrowser.getDriverInstance().switchTo().window(previous);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_952 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
	}

}
