package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_A_357 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on one content location: Verify that the alert section is added in PreQC filter default action."
									+"Verify on one content location: Verify that the alert section is added in PostQC filter default action.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_357, SF_A_358");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_A_357(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_A_357, SF_A_358 . ", 1);
		/** Register Smart Folder **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_A_357", "SmartFolder REST API", null).getBody().asString()).optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		SmartFolder.accessSmartFolder().gotoSF_DefaultActions("Pre QC");
		
		
		List<String> optionTexts = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//select[@data-dojo-attach-point='alertOptions']/option"))
                .stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());


		List<String> expectedList = Arrays.asList(
		        "-- Select event --",
		        "Default Action executes",
		        "File verified without problem",
		        "File verified with warnings",
		        "File verified with errors",
		        "File verified with fatal errors",
		        "Result is incomplete or unknown",
		        "Task is completed",
		        "Task is started",
		        "Task is aborted",
		        "Task is cancelled",
		        "File copy or move starts",
		        "File copy or move ends",
		        "Pre QC Action Failed",
		        "Script Execution Started",
		        "Script Execution Completed",
		        "File Deleted"
		);
		
		int flag = 0;
		if (new HashSet<>(expectedList).equals(new HashSet<>(optionTexts))) {
			flag++;
		    System.out.println("Dropdown contains all expected values (order ignored)");
		}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Dropdown contains all expected alerts in Default Pre QC ", 1, "EQ", flag==1?1:0, 1);
		
//		SmartFolder.accessSmartFolder().gotoSF_DefaultActions("Post QC");
		
		SmartFolder.accessSmartFolder().clickonLabel("Post QC");
		
		String xpath2 = "//select[@data-dojo-attach-point='alertOptions']/option";

		List<WebElement> optionElements2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2));

		List<String> optionTexts2 = optionElements2.stream()
		        .map(e -> e.getText().trim())
		        .collect(Collectors.toList());

		List<String> expectedList2 = Arrays.asList(
		        "-- Select event --",
		        "Default Action executes",
		        "File copy or move starts",
		        "File copy or move ends",
		        "Report is copied",
		        "Correction Started",
		        "Correction Finished",
		        "Script Execution Started",
		        "Script Execution Completed",
		        "File Deleted",
		        "Post QC Action Failed"
		);

		
		flag = 0;
		if (new HashSet<>(expectedList2).equals(new HashSet<>(optionTexts2))) {
			flag++;
		    System.out.println("Dropdown contains all expected values (order ignored)");
		}

		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Dropdown contains all expected alerts in Default Post QC. ", 1, "EQ", flag==1?1:0, 1);
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_357 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}

}
