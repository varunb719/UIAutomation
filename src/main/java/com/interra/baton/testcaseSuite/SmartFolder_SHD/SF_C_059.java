package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_C_059 {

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
		attributeMap.put("SCENARIO","Verify on one content location: Verify that on creating 12-15 filters all filters are displayed properly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_059");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_059(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_059 . ", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		/** Register Smart Folder **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/** Change the Smart folder to Advance mode **/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		for(int i = 0 ; i<9;i++) {
			outermap = new TreeMap<String, TreeMap<String, String[]>>();
			innemap = new TreeMap<String, String[]>();
			inneMap1 = new TreeMap<String, String[]>();
			inneMap2 = new TreeMap<String, String[]>();
			innemap.put("Filter Name", new String[] { "PreQC_"+i });
			outermap.put("Basic Information", innemap);
			inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
			outermap.put("Criteria selection:", inneMap1);
			inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
			outermap.put("Perform this action", inneMap2);
			SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
			
			
		}
		
		/** Now Add Post QC **/
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy Report", new String[]{"PDF",moveLocation,"Detailed Report"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		
		for(int i = 0 ; i<9;i++) {
			outermap = new TreeMap<String, TreeMap<String, String[]>>();
			innemap = new TreeMap<String, String[]>();
			inneMap1 = new TreeMap<String, String[]>();
			inneMap2 = new TreeMap<String, String[]>();
			innemap.put("Filter Name", new String[] { "POSTQC_"+i });
			outermap.put("Basic Information", innemap);
			inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
			outermap.put("Criteria selection:", inneMap1);
			inneMap2.put("Copy Report", new String[]{"PDF",moveLocation,"Detailed Report"});
			outermap.put("Perform this action", inneMap2);
			SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
			
		}
		
		/**Navigate to Smart Folders Again**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Open the smart Folder**/
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		/**Now click on 'QC' In pre QC Filter such that the bottom grid appears**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("PREFILTERSLIST").getElementObj())) {
			if(elem.getText().trim().equals("QC")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : QC element in PRE-QC is found. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}//POSTQCFILTERLIST
		/**Now verify that bottom grid appears.**/
		
		int flag =0;
		// 1. Locate the whole block
		WebElement infoBlock = objBrowser.getDriverInstance().findElement(By.cssSelector("div.filterInfoView"));

		// 2. Get entire visible text
		String actualText = infoBlock.getText().trim();

		// 3. Build expected text (must match exactly)
		String expectedText = 
		        "Filter : PreQC\n" +
		        "If A file matches all of the following criteria :\n" +
		        "File Name matches *.*\n" +
		        "Then Perform following actions:\n" +
		        "QC with QuickTime MP4 Test Plan";

		// 4. Optional: normalize multiple spaces + newlines
		actualText = actualText.replaceAll("\\s+", " ").trim();
		String normalizedExpected = expectedText.replaceAll("\\s+", " ").trim();

		// 5. Compare
		if (actualText.equals(normalizedExpected)) {
		    System.out.println("✔ Text matched!");
		    flag=1;
		} 
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Bottom Grid is displayed for PREQC Filter ", 1, "EQ", flag, 1);
		
		flag=0;
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("POSTQCFILTERLIST").getElementObj())) {
			if(elem.getText().trim().equals("Copy Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Copy Report element in POST-QC is found. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		
		// 1. Locate the POST filter info block
		WebElement postFilterInfoBlock = objBrowser.getDriverInstance().findElement(
		        By.cssSelector("div.filterInfoView[data-dojo-attach-point='postfiltersInfoView']")
		);

		// 2. Get the entire visible text
		String actualPostText = postFilterInfoBlock.getText().trim();

		// 3. Build expected text (logical structure)
		String expectedPostText =
		        "Filter : POSTQC\n" +
		        "If A file matches all of the following criteria :\n" +
		        "File Name matches *.*\n" +
		        "Then Perform following actions:\n" +
		        "Copy report to "+ moveLocation;

		// 4. Normalize whitespaces (to avoid issues with extra spaces/newlines)
		actualPostText = actualPostText.replaceAll("\\s+", " ").trim();
		String normalizedExpectedPost = expectedPostText.replaceAll("\\s+", " ").trim();

		// 5. Compare
		if (actualPostText.equals(normalizedExpectedPost)) {
		   flag=1;
		}

		
		
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content is properly displayed in Bottom Grid for POST-QC. ", 1, "EQ", flag, 1);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_059 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		Folders.accessFolders().addPatternExtension("xml", "Extension");
	}

}
