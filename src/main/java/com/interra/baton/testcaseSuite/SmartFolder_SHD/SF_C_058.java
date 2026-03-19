package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_C_058 {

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
		attributeMap.put("SCENARIO","<Verify that on clicking any Pre/Post-QC Folder filter info should be displayed on bottom grid.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_058");
		attributeMap.put("SVN_REVISION","94922");
	}

	public SF_C_058(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_058 . ", 1);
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
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("prefiltersInfoView") && elem.isDisplayed()) {
				flag =1;
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Bottom Grid is displayed. ", 1, "EQ", flag, 1);
		/***Now verify the content in bottom grid**/
		flag =0;
		String content = null;
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("prefiltersInfoView")) {
				for(WebElement ele : ElementParser.accessParser().getListOfElements("div", elem)) {
					if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("filterInfoDiv")) {
						content = ele.getText().trim();
						break outer;
					}
				}
			}
		}
		if(content != null && content.contains("QuickTime MP4 Test Plan") && content.contains("File Name") && content.contains("matches") && content.contains("*.*")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content is properly displayed in Bottom Grid. ", 1, "EQ", flag, 1);
		/**Verify the above for Post-QC Filters***/
		/**Now click on 'QC' In post QC Filter such that the bottom grid appears**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("POSTQCFILTERLIST").getElementObj())) {
			if(elem.getText().trim().equals("Copy Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Copy Report element in POST-QC is found. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}//POSTQCFILTERLIST
		/**Now verify that bottom grid appears.**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("postfiltersInfoView") && elem.isDisplayed()) {
				flag =1;
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Bottom Grid is displayed for POST-QC. ", 1, "EQ", flag, 1);
		/***Now verify the content in bottom grid**/
		flag =0;
		content = null;
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("postfiltersInfoView")) {
				for(WebElement ele : ElementParser.accessParser().getListOfElements("div", elem)) {
					if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("filterInfoDiv")) {
						content = ele.getText().trim();
						break outer;
					}
				}
			}
		}
		if(content != null && content.contains("Copy report to") && content.contains("File Name") && content.contains("matches") && content.contains("*.*") && content.contains(moveLocation)) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content is properly displayed in Bottom Grid for POST-QC. ", 1, "EQ", flag, 1);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_058 ..... ",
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
