package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_953 {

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
		attributeMap.put("SCENARIO", "Verify that alert on Baton Health page for smart folder Pre QC filter Copy operation Failure is displayed with file name and Smart folder name ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_953");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_953(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_953 ..... ",

				1);

		String path_notAccessible = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953_notAccessible");
		String path_notWatched = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953_notWatched");
		String path_notConfigured = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953_notConfigured");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path_notAccessible);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path_notWatched);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path_notConfigured);


		String SFId_notAccessible = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path_notAccessible, "SF_A_953", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId_notAccessible == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		String SFId_notConfigured = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path_notConfigured, "SF_A_953", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId_notConfigured == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		String SFId_notWatched = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path_notWatched, "SF_A_953", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId_notWatched == null) {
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
		innerMap2.put("nothing", new String[] {  });
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId_notAccessible, "Pre QC", null);

		

		ArrayList<String> list = new ArrayList<String>();
		list.add(path_notAccessible);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		
		SuiteUtility.accessSuiteUtility().deleteFolder(path_notAccessible);
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("nothing", new String[] {  });
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId_notWatched, "Pre QC", null);
		
		
		
		
		
		int count = 0;
		Dashboard.accessDashBoards().goToBatonHealthPage("Smart Folder");
		
		
		 List<String> expectedHeaders = Arrays.asList(
		            "Name",
		            "Path",
		            "Configured",
		            "Watched",
		            "Access"
		    );

		    // Locate all header columns
		    List<WebElement> headerElements = this.objBrowser.getDriverInstance().findElements(
		            By.xpath("//thead[contains(@class,'v-data-table-header')]//th//span")
		    );

		    List<String> actualHeaders = new ArrayList<>();

		    for (WebElement header : headerElements) {
		        actualHeaders.add(header.getText().trim());
		    }
		    int flag=0;
		    // Assertion
		    for (String expected : expectedHeaders) {
		       if(actualHeaders.contains(expected)) {
		    	   flag++;
		       }
		    }
		
		    this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :All the expected headers are available  ....." + " .. ", 1, "EQ",
					flag == 5 ? 1 : 0, 1);
		    
		    int matchCounter = 0;

		    Map<String, Map<String, String>> expectedTableState = new HashMap<>();

		    Map<String, String> notWatchedState = new HashMap<>();
		    notWatchedState.put("Configured", "mdi-check-circle-outline");
		    notWatchedState.put("Watched", "mdi-close-circle-outline");
		    notWatchedState.put("Access", "mdi-check-circle-outline");

		    expectedTableState.put(path_notWatched, notWatchedState);

		    // ---- ADD MORE PATHS ----
		    Map<String, String> notAccessibleState = new HashMap<>();
		    notAccessibleState.put("Configured", "mdi-check-circle-outline");
		    notAccessibleState.put("Watched", "mdi-check-circle-outline");
		    notAccessibleState.put("Access", "mdi-close-circle-outline");

		    expectedTableState.put(path_notAccessible, notAccessibleState);
		    
		    Map<String, String> notConfiguredState = new HashMap<>();
		    notConfiguredState.put("Configured", "mdi-close-circle-outline");
		    notConfiguredState.put("Watched", "mdi-close-circle-outline");
		    notConfiguredState.put("Access", "mdi-check-circle-outline");

		    expectedTableState.put(path_notConfigured, notConfiguredState);


		 // HEADER → COLUMN INDEX
		 Map<String, Integer> headerIndex = new HashMap<>();

		 List<WebElement> headers = this.objBrowser.getDriverInstance().findElements(
		         By.cssSelector("thead.v-data-table-header th span")
		 );

		 for (int i = 0; i < headers.size(); i++) {
		     headerIndex.put(headers.get(i).getText().trim(), i);
		 }

		 // VALIDATION + COUNTER
		 List<WebElement> rows = this.objBrowser.getDriverInstance().findElements(By.cssSelector("tbody tr"));

		 for (WebElement row : rows) {

		     List<WebElement> cells = row.findElements(By.tagName("td"));
		     String path = cells.get(headerIndex.get("Path")).getText().trim();

		     if (!expectedTableState.containsKey(path)) {
		         continue;
		     }

		     Map<String, String> expectedIcons = expectedTableState.get(path);

		     for (Map.Entry<String, String> entry : expectedIcons.entrySet()) {

		         String header = entry.getKey();
		         String expectedIcon = entry.getValue();

		         WebElement icon = cells
		                 .get(headerIndex.get(header))
		                 .findElement(By.tagName("i"));

		         String actualClass = icon.getAttribute("class");

		         if (actualClass.contains(expectedIcon)) {
		             matchCounter++;
		         }
		     }
		 }

		 System.out.println("Matched icon count: " + matchCounter);
		 
		 this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :All the UI itmes to check ar working fine  ....." + " .. ", 1, "EQ",
					matchCounter == 9 ? 1 : 0, 1);



		    
		    
		    
		    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953"));
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_953 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {

		}
		String path_notAccessible = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953_notAccessible");
		String path_notWatched = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953_notWatched");
		String path_notConfigured = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_953_notConfigured");
		SuiteUtility.accessSuiteUtility().deleteFolder(path_notAccessible);
		SuiteUtility.accessSuiteUtility().deleteFolder(path_notWatched);
		SuiteUtility.accessSuiteUtility().deleteFolder(path_notConfigured);
	}

}

